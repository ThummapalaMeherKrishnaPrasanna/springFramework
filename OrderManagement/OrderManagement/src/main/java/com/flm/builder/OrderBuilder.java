package com.flm.builder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.flm.dto.NewOrderItemRequestDTO;
import com.flm.dto.NewOrderRequestDTO;
import com.flm.dto.OrderItemsResponseDTO;
import com.flm.dto.OrderResponseDTO;
import com.flm.dto.OrderStatus;
import com.flm.model.Order;
import com.flm.model.OrderItem;

public class OrderBuilder {
	
	public static Order buildOrderFromNewOrderRequestDTO(NewOrderRequestDTO newOrderRequestDTO) {
		
		List<NewOrderItemRequestDTO> newOrderItemRequestDTO = newOrderRequestDTO.getNewOrderItemRequestDTO();
		
		List<OrderItem> orderItemsList = new ArrayList<>();
		
		for(NewOrderItemRequestDTO newOrderItemRequestDTOOne : newOrderItemRequestDTO) {
		
			OrderItem orderItem = OrderItemsBuilder.buildOrderItemsFromNewOrderItemRequestDTO(newOrderItemRequestDTOOne);
			
			orderItemsList.add(orderItem);
		}
		
		return Order.builder()
		     .name(newOrderRequestDTO.getName())
		     .dateOfOrder(LocalDate.now())
		     .numberOfItems(newOrderRequestDTO.getNumberOfItems())
		     .totalPrice(newOrderRequestDTO.getTotalPrice())
		     .orderStatus(OrderStatus.PLACED)
		     .orderitem(orderItemsList)
		     .build();	
	}
	
	public static OrderResponseDTO buildOrderResponseDTOFromOrder(Order order) {
		
		List<OrderItem> orderitem = order.getOrderitem();
		
		List<OrderItemsResponseDTO> orderItemsResponseDTOList = new ArrayList<>();
		
		for(OrderItem orderItem : orderitem) {
			
			OrderItemsResponseDTO orderItemsResponseDTO = new OrderItemsResponseDTO();
			
			OrderItemsResponseDTO orderItemResponseDTOFromOrderItem = OrderItemsBuilder.buildOrderItemResponseDTOFromOrderItem(orderItem);
			
			orderItemsResponseDTOList.add(orderItemResponseDTOFromOrderItem);
			
		}
				
	   return	OrderResponseDTO.builder()
	   				.orderId(order.getOrderId())
	   				.name(order.getName())
	   				.dateOfOrder(order.dateOfOrder)
	   				.numberOfItems(order.numberOfItems)
	   				.totalPrice(order.getTotalPrice())
	   				.orderStatus(order.getOrderStatus())
	   				.orderItemsResponseDTO(orderItemsResponseDTOList)
					.build();
	}
}
