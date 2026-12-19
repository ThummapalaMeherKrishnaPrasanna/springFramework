package com.flm.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flm.Exception.ItemNotFoundException;
import com.flm.dao.ItemRepository;
import com.flm.dto.AddItemRequestDTO;
import com.flm.dto.ItemResponseDTO;
import com.flm.dto.UpdateItemRequestDTO;
import com.flm.model.Item;


@Service
public class ItemServiceImpl implements ItemService{
	
	public static final Logger logger =  LoggerFactory.getLogger(ItemServiceImpl.class); 
	
	@Autowired
	ItemRepository itemRepository;
	
	@Override
	public ItemResponseDTO saveItem(AddItemRequestDTO addItemRequestDTO) {
		
		logger.trace("Entered into Item service impl");
		
		logger.debug("Service impl recived AddItemRequestDTO : {} " , addItemRequestDTO);
		
		logger.trace("Created entity class object for Item");
		Item item = new Item();
		
		item.setItemName(addItemRequestDTO.getItemName());
		item.setCategory(addItemRequestDTO.getCategory());
		item.setPrice(addItemRequestDTO.getPrice());
		item.setQuantity(addItemRequestDTO.getQuantity());
		item.setDiscount(addItemRequestDTO.getDiscount());
		item.setRating(0);
		
		logger.trace("Values are set to item");
		
		
		Item savedItem = itemRepository.save(item);
		logger.info("Item is saved in data base : {}" , item);
		
		
		logger.trace("Created item response DTO object");
		ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
		
		logger.trace("Values are set to Item Response DTO");
		
		itemResponseDTO.setItemId(savedItem.getItemId());
		itemResponseDTO.setItemName(savedItem.getItemName());
		itemResponseDTO.setCategory(savedItem.getCategory());
		itemResponseDTO.setPrice(savedItem.getPrice());
		itemResponseDTO.setQuantity(savedItem.getQuantity());
		itemResponseDTO.setDiscount(savedItem.getDiscount());
		itemResponseDTO.setRating(savedItem.getRating());
		logger.info("Item Response DTO object : {}" , itemResponseDTO);
		
		logger.debug("Returning Item Response DTO : {}" , itemResponseDTO);
		
		logger.trace("Returning Item Response DTO");
		return itemResponseDTO;
	}

	@Override
	public ItemResponseDTO getItemById(long id) {
		
		ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
		
		Optional<Item> byId = itemRepository.findById(id);
		
		Item item = byId
				.orElseThrow(() -> new  ItemNotFoundException("Item not found with Id : "+ id));
				
//		itemResponseDTO.setItemId(item.getItemId());
//		itemResponseDTO.setItemName(item.getItemName());
//		itemResponseDTO.setCategory(item.getCategory());
//		itemResponseDTO.setPrice(item.getPrice());
//		itemResponseDTO.setQuantity(item.getQuantity());
//		itemResponseDTO.setDiscount(item.getDiscount());
//		itemResponseDTO.setRating(item.getRating());
		
		
		BeanUtils.copyProperties(item, itemResponseDTO);
		
		return itemResponseDTO;
	}

	@Override
	public List<ItemResponseDTO> getAllItems() {
		
		List<Item> list = itemRepository.findAll();
		
		List<ItemResponseDTO> items = list.stream()
									.map(item -> {
										
										ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
										BeanUtils.copyProperties(item, itemResponseDTO);
										
										return itemResponseDTO;

									})
									.collect(Collectors.toList());
		
		
//		
//		for(Item item : list) {
//			
//			ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
//			
//			BeanUtils.copyProperties(item, itemResponseDTO);
//			
//			items.add(itemResponseDTO);
//		}
		
		return items;
	}

	@Override
	public ItemResponseDTO updateItemById(long id, UpdateItemRequestDTO updateItemRequestDTO) {
		
		Optional<Item> byId = itemRepository.findById(id);
		
		Item item = byId.get();
		
		BeanUtils.copyProperties(updateItemRequestDTO, item);
	
		Item savedItem = itemRepository.save(item);
		
		ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
		
		BeanUtils.copyProperties(savedItem, itemResponseDTO);

		return itemResponseDTO;
	}

	@Override
	public void deleteItemById(long id) {
		
		itemRepository.deleteById(id);
		
	}

	@Override
	public List<ItemResponseDTO> getItemsByName(String itemName) {
			
		List<ItemResponseDTO> items = new ArrayList<>();
		
	
		List<Item> list = itemRepository.findByItemNameStartingWith(itemName);
		
		for(Item item : list) {
			
			ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
			
			BeanUtils.copyProperties(item, itemResponseDTO);
			
			items.add(itemResponseDTO);
		}

		return items;
	}

	@Override
	public List<ItemResponseDTO> getItemsByNameContaining(String itemName) {
		
		List<ItemResponseDTO> items = new ArrayList<>();
		
		List<Item> itemNameContain = itemRepository.findByItemNameContains(itemName);
		
		for(Item item : itemNameContain) {
				
			ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
			
			BeanUtils.copyProperties(item, itemResponseDTO);
			
			items.add(itemResponseDTO);
			
		}
		
		return items;
		
	}

	@Override
	public List<ItemResponseDTO> getItemByRatingGreaterThan(double rating) {
		
		
		List<ItemResponseDTO> items = new ArrayList<>();
			
		List<Item> ratingGreaterThan = itemRepository.findByRatingGreaterThan(rating);
		
		for(Item item : ratingGreaterThan) {
			
			ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
			
			BeanUtils.copyProperties(item, itemResponseDTO);
		
			items.add(itemResponseDTO);
			
		}
		
		return items;
	}

	@Override
	public List<ItemResponseDTO> getItemByPriceBetween(double minprice , double maxprice) {
		
		List<ItemResponseDTO> items = new ArrayList<>();
		
		List<Item> priceInBetween = itemRepository.findByPriceBetween(minprice ,maxprice);
		
		for(Item item : priceInBetween) {
				
			ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
			
			BeanUtils.copyProperties(item, itemResponseDTO);
			
			items.add(itemResponseDTO);
		}
		
		return items;
	}

	@Override
	public ItemResponseDTO updateRatingByItemId(long id, double rating) {
		
		itemRepository.updateRatingByItemId(id, rating);
		
		ItemResponseDTO itemResponseDTO = getItemById(id);

		return itemResponseDTO;
	}

	

	

	

}
