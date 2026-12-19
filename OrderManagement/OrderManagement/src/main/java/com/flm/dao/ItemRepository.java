package com.flm.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.flm.model.Item;

import jakarta.transaction.Transactional;

@Repository
public interface ItemRepository extends JpaRepository<Item , Long>{
	
	
	//@Query("Select i From Item i where i.itemName = :itemName ")
	public List<Item> findByItemNameStartingWith(String itemName);
	
	public List<Item> findByItemNameContains(String itemName);
	
	public List<Item> findByRatingGreaterThan(double rating);
	
	public List<Item> findByPriceBetween(double minprice ,double maxprice);
	
	@Query("update Item set rating = :rating where itemId = :itemId")
	@Modifying
	@Transactional
	public int updateRatingByItemId(long itemId , double rating);

}
