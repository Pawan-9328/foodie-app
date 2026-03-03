package com.substring.foodie.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import com.substring.foodie.dto.RestaurantDto;

public interface RestaurantService {

    //add logic 

    RestaurantDto add(RestaurantDto restaurantDto);
    RestaurantDto update(RestaurantDto restaurantDto, String id);

    void delete(String delete); 

    RestaurantDto get(String id);

    //getAll
    Page<RestaurantDto> getAll(Pageable pageable);

    List<RestaurantDto> searchByName(String keyword);

    //extra service add these services 
    Page<RestaurantDto> getOpenRestaurants(Pageable pageable);




    
}
