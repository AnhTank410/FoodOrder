package com.example.foodorder.service.Impl;

import org.springframework.stereotype.Service;

import com.example.foodorder.dto.PaymentDTO;
import com.example.foodorder.entities.Order;
import com.example.foodorder.entities.Payment;
import com.example.foodorder.repository.OrderRepository;
import com.example.foodorder.repository.PaymentRepository;
import com.example.foodorder.service.PaymentService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    @Override
    @Transactional
    public boolean addPayment(PaymentDTO paymentDTO) {
        try {
            Payment payment = new Payment();
            payment.setMethod(paymentDTO.getMethod());
            payment.setCustomerName(paymentDTO.getCustomerName());
            payment.setCustomerEmail(paymentDTO.getCustomerEmail());
            payment.setTotalPrice(paymentDTO.getTotalPrice());
            payment.setCustomerPhoneNumber(paymentDTO.getCustomerPhoneNumber());
            payment = paymentRepository.save(payment);
            for(int orderID : paymentDTO.getOrderIDList()){
                Order order = orderRepository.getOrderById(orderID);
                order.setPayment(payment);
                orderRepository.save(order);
            }


        } catch (Exception e){
            log.error("Error processing payment: {}", e.getMessage(), e);
        }
        return false;
    }
}
