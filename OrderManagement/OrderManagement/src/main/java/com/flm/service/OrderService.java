package com.flm.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.flm.dto.NewOrderRequestDTO;
import com.flm.dto.OrderResponseDTO;

@Service
public interface OrderService {
	
	public OrderResponseDTO placeOrder(NewOrderRequestDTO newOrderRequestDTO);

}
