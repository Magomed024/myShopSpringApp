package com.example.demo.order;

import com.example.demo.entity.payment.Payment;
import com.example.demo.entity.user.User;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "app_orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne()
    @JoinColumn(name = "app_users_id",nullable = false)
    private User userId;

    private BigDecimal amount;

    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private LocalDateTime createAt;

    @OneToOne()
    @JoinColumn(name = "app_orderItems_id",nullable = false)
    private OrderItems orderItemsId;

    @OneToMany(mappedBy = "order")
    private List<Payment> payments;


    public Order() {
    }

    public OrderItems getOrderItemsId() {
        return orderItemsId;
    }

    public void setOrderItemsId(OrderItems orderItemsId) {
        this.orderItemsId = orderItemsId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUserId() {
        return userId;
    }

    public void setUserId(User userId) {
        this.userId = userId;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
