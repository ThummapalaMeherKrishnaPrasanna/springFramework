package com.flm.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponseDTO {
		
	public long orderId;
	
	public String name;
	
	public LocalDate dateOfOrder;
	
	public int numberOfItems;
	
	private double totalPrice;
	
	private OrderStatus orderStatus;
	
	private List<OrderItemsResponseDTO> orderItemsResponseDTO;

}
