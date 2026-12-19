package com.flm.builder;

import com.flm.dto.NewOrderItemRequestDTO;
import com.flm.dto.OrderItemsResponseDTO;
import com.flm.model.OrderItem;

public class OrderItemsBuilder {
	
	public static OrderItem buildOrderItemsFromNewOrderItemRequestDTO(NewOrderItemRequestDTO newOrderItemRequestDTO) {
		
		return OrderItem.builder()
				 .orderItemPrice(newOrderItemRequestDTO.getOrderItemPrice())
				 .orderItemQuantity(newOrderItemRequestDTO.getOrderItemQuantity())
				 .discount(newOrderItemRequestDTO.getDiscount())
				 .build();
	}
	
	public static OrderItemsResponseDTO buildOrderItemResponseDTOFromOrderItem (OrderItem orderItem) {
		
		return OrderItemsResponseDTO.builder()
				.orderItemId(orderItem.getOrderItemId())
				.itemId(orderItem.getItem().getItemId())
				.itemName(orderItem.getItem().getItemName())
				.orderItemPrice(orderItem.getOrderItemPrice())
				.orderItemQuantity(orderItem.getOrderItemQuantity())
				.discount(orderItem.getDiscount())
				.build();
		
	}
}


