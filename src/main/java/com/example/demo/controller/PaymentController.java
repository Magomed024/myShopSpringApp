package com.example.demo.controller;

import com.example.demo.entity.payment.Payment;
import com.example.demo.entity.payment.PaymentMethod;
import com.example.demo.entity.payment.PaymentStatus;
import com.example.demo.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
@RequestMapping("/api/payments")
public class PaymentController {


    private final PaymentService paymentService;


    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }


    @PostMapping
    public String createPayment(@RequestParam Long orderId,
                                 @RequestParam PaymentMethod method) {

        return paymentService.createPayment(orderId, method);

    }

    @PatchMapping("/{id}/status")
    public Payment updateStatus(@PathVariable Long id,
                                @RequestParam PaymentStatus status) {

        return paymentService.updateStatus(id, status);
    }


    @GetMapping("/success")
    public String success(@RequestParam Map<String, String> params) {
        String token = params.get("token");
        paymentService.confirmPayment(token);
        return "Payment SUCCESS";
    }



    @GetMapping("/cancel")
    public String cancel() {
        return "Payment CANCELLED";
    }


}
