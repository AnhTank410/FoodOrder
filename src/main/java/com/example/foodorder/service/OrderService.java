package com.example.foodorder.service;


import com.example.foodorder.dto.OrderDTO;
import com.example.foodorder.payload.Reponse.OrderResponse;
import com.example.foodorder.payload.Reponse.OrderResponseDetail;
import com.example.foodorder.payload.ResponseData;

import java.util.List;

public interface OrderService {
    ResponseData addOrder (OrderDTO orderDTO);
    List<OrderResponseDetail> getAllToServe();
    Boolean serveOrder(Integer id);
    OrderResponseDetail getDetail(Integer id);
    List<OrderResponse> getAll();
}
