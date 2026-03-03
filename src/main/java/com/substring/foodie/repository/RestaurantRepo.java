package com.substring.foodie.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.substring.foodie.entity.Restaurant;

@Repository
public interface RestaurantRepo extends JpaRepository<Restaurant, String>{
     List<Restaurant> findByNameContainingIgnoreCase(String keyword);

     Page<Restaurant> findByIsOpen(boolean isOpen, Pageable pageable);


}
