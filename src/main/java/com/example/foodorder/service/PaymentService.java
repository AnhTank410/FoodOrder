package com.example.foodorder.service;

import com.example.foodorder.dto.PaymentDTO;

public interface PaymentService {
    boolean addPayment(PaymentDTO paymentDTO);
}
