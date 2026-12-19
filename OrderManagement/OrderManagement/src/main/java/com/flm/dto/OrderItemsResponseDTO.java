package com.flm.dto;

import com.flm.model.Item;
import com.flm.model.Order;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItemsResponseDTO {
	
	private long orderItemId;
	
	private long itemId;
	
	private String itemName;
	
	private double orderItemPrice;
	
	private int orderItemQuantity;
	
	private int discount;
	
}
