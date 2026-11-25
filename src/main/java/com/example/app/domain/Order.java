package com.example.app.domain;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class Order {
private int orderId;
private int memberId;
private LocalDateTime orderDate;
private String deliveryTime;
private String deliveryAddress;
private int totalAmount;
private String orderStatus;

}
