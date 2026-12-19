package com.flm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flm.builder.OrderBuilder;
import com.flm.dao.ItemRepository;
import com.flm.dao.OrderRepository;
import com.flm.dto.NewOrderItemRequestDTO;
import com.flm.dto.NewOrderRequestDTO;
import com.flm.dto.OrderResponseDTO;
import com.flm.model.Item;
import com.flm.model.Order;
import com.flm.model.OrderItem;

@Service
public class OrderServiceImpl implements OrderService{

	@Autowired
	OrderRepository orderRepository;
	
	
	private final ItemRepository itemRepository;
	
	OrderServiceImpl(ItemRepository itemRepository) {
		this.itemRepository = itemRepository;
	}
	
	@Override
	public OrderResponseDTO placeOrder(NewOrderRequestDTO newOrderRequestDTO) {

		Order order = OrderBuilder.buildOrderFromNewOrderRequestDTO(newOrderRequestDTO); 
		
		List<NewOrderItemRequestDTO> newOrderItemRequestDTOs = newOrderRequestDTO.getNewOrderItemRequestDTO();
		
		List<OrderItem> orderItems = order.getOrderitem();
		
		for(int i=0; i<newOrderItemRequestDTOs.size(); i++) {
			
			long itemId = newOrderItemRequestDTOs.get(i).getItemId();
			
			Item item = itemRepository.findById(itemId).get();
			
			OrderItem orderItem = orderItems.get(i);
			
			orderItem.setItem(item);
			orderItem.setOrder(order);
			
			
			
     	}
		
		Order savedOrder = orderRepository.save(order);
		
		return OrderBuilder.buildOrderResponseDTOFromOrder(savedOrder);
		
	}

}
