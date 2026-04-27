package com.example.demo.service;

import com.example.demo.entity.payment.Payment;
import com.example.demo.entity.payment.PaymentMethod;
import com.example.demo.entity.payment.PaymentStatus;
import com.example.demo.order.Order;
import com.example.demo.repository.OrdersRepository;
import com.example.demo.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    private final OrdersRepository ordersRepository;

    private final PayPalClient payPalClient;


    public PaymentService(PaymentRepository paymentRepository, OrdersRepository ordersRepository, PayPalClient payPalClient) {
        this.paymentRepository = paymentRepository;
        this.ordersRepository = ordersRepository;
        this.payPalClient = payPalClient;
    }




    public Payment updateStatus(Long paymentId, PaymentStatus status) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setPaymentStatus(status);
        return paymentRepository.save(payment);

    }


    public String createPayment(Long orderId, PaymentMethod method) {

        Order order = ordersRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        BigDecimal amount = order.getAmount();
        Payment payment = new Payment();
        payment.setPaymentMethod(method);
        payment.setOrder(order);
        payment.setCreatedAt(LocalDateTime.now());
        payment.setAmount(amount);
        payment.setPaymentStatus(PaymentStatus.PENDING);

        Map response = payPalClient.createOrder(amount);
        if (method == PaymentMethod.PAYPAL) {
            String orderIdFromPayPal = (String) response.get("id");
            payment.setProvider("PAYPAL");
            payment.setCurrency("USD");
            payment.setProviderTransactionId(orderIdFromPayPal);
        }

        paymentRepository.save(payment);
        List<Map<String,String>> links = (List<Map<String, String>>) response.get("links");

        return links.stream()
                .filter(l -> "approve".equals(l.get("rel")) || "payer-action".equals(l.get("rel")))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No approve link"))
                .get("href");

    }


    public Payment confirmPayment(String providerTransactionId) {

        Payment payment = paymentRepository.findByProviderTransactionId(providerTransactionId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payPalClient.captureOrder(providerTransactionId);

        payment.setPaymentStatus(PaymentStatus.SUCCESS);

        return paymentRepository.save(payment);

    }

}
