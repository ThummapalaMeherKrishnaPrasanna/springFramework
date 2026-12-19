package com.flm.dto;

import com.flm.model.Item;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NewOrderItemRequestDTO {
	
	private long itemId;
	
	private double orderItemPrice;
	
	private int orderItemQuantity;
	
	private int discount;
}
