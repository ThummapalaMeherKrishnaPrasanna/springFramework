package com.flm.service;

import java.util.List;

import com.flm.dto.AddItemRequestDTO;
import com.flm.dto.ItemResponseDTO;
import com.flm.dto.UpdateItemRequestDTO;
import com.flm.model.Item;

public interface ItemService {
	
	public ItemResponseDTO saveItem(AddItemRequestDTO addItemRequestDTO);
	
	public ItemResponseDTO getItemById(long id);
	
	public List<ItemResponseDTO> getAllItems();
	
	public ItemResponseDTO updateItemById(long id , UpdateItemRequestDTO updateItemRequestDTO);
	
	public void deleteItemById(long id);
	
	public List<ItemResponseDTO> getItemsByName(String itemName);

	public List<ItemResponseDTO> getItemsByNameContaining(String itemName);
	
	public List<ItemResponseDTO> getItemByRatingGreaterThan(double rating);
	
	public List<ItemResponseDTO> getItemByPriceBetween(double minprice , double maxprice);

	public ItemResponseDTO updateRatingByItemId(long id, double rating);

	
	
}
