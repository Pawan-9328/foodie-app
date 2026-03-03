package com.substring.foodie.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "foodie_restaurant")
@Getter
@Setter
public class Restaurant {

    @Id
    private String id;

    private String name;
    
    @Column
    private String description;
    private String address;
    private LocalTime openTime;
    private LocalTime closeTime;

    private Boolean   isOpen = true;
     
     private LocalDateTime createdDate;

  //TODO: where is image store 
    private String banner;

    @ManyToOne
    private User user;



}
