package com.flm.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.flm.dto.AddItemRequestDTO;
import com.flm.dto.ItemResponseDTO;
import com.flm.dto.UpdateItemRequestDTO;
import com.flm.model.Item;
import com.flm.service.ItemService;

import io.micrometer.core.annotation.Counted;

@RestController
@RequestMapping("/items")
public class ItemController {
		
	Logger logger = LoggerFactory.getLogger(ItemController.class);
	
	
	@Autowired
	ItemService itemService;
	
	@PostMapping("/add")
	public ResponseEntity<ItemResponseDTO> addItem(@RequestBody AddItemRequestDTO additemRequestDTO) {
		
		 logger.trace("Entered into Item Controller");
		 
		 logger.debug("Controller recived request :{}" ,additemRequestDTO);
		 
		 logger.trace("Sending AddItemRequestDTO request to Item service");
		 
		 ItemResponseDTO itemResponseDTO = itemService.saveItem(additemRequestDTO);
		 
		 
		 logger.trace("Returning response from controller");
		 
		 return new ResponseEntity<>(itemResponseDTO , HttpStatus.CREATED);
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<ItemResponseDTO> getItemById(@PathVariable long id) {
		
		ItemResponseDTO itemResponseDTO = itemService.getItemById(id);
		return new ResponseEntity<>(itemResponseDTO , HttpStatus.OK);
	}
	
	@GetMapping
	@Counted(value = "order.placed.count")
	public ResponseEntity<List<ItemResponseDTO>> getAllItems(){
		List<ItemResponseDTO> allItems = itemService.getAllItems();
		
		return ResponseEntity.ok(allItems);
	}
	
	
	@PutMapping("/update/{id}")
	public ItemResponseDTO getItemsById(@PathVariable long id , @RequestBody UpdateItemRequestDTO updateItemRequestDTO) {
		
		return itemService.updateItemById(id , updateItemRequestDTO);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteItemById(@PathVariable long id) {
		
		itemService.deleteItemById(id);
		
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
	@GetMapping("/byname/{itemName}")
	public List<ItemResponseDTO> getItemsByName(@PathVariable String itemName){
		
		return itemService.getItemsByName(itemName);
	}
	
	@GetMapping("/byname/con/{itemName}")
	public List<ItemResponseDTO> getItemByNameContaining(@PathVariable String itemName){
		
		return itemService.getItemsByNameContaining(itemName);
	}
	
	@GetMapping("/rating/{rating}")
	public List<ItemResponseDTO> getItembyRatingGreaterThan(@PathVariable double rating){
		
		return itemService.getItemByRatingGreaterThan(rating);
	}
	
	@PutMapping("/updaterating")
	public ResponseEntity<ItemResponseDTO> updateRatingByItemId(long id , double rating){
		
		ItemResponseDTO itemResponseDTO = itemService.updateRatingByItemId(id , rating);
		
		return new ResponseEntity<>(itemResponseDTO , HttpStatus.OK);
	}
	
	@GetMapping("/price/{minprice}/{maxprice}")
	public List<ItemResponseDTO> getItemByPriceBetween(@PathVariable double minprice , @PathVariable double maxprice){
	
		return itemService.getItemByPriceBetween(minprice , maxprice);
	}
}
