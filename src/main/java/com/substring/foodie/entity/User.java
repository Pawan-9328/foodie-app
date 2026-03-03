package com.substring.foodie.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "foodie_users")
@Getter
@Setter
public class User {

    @Id
    private String id;

    @Column(unique = true, nullable = false)
    private String name;  

    @Column(unique = true, nullable = false)
    private String email;
    private String address;
    private String password;
    private String phoneNumber;


    @Enumerated(EnumType.STRING)
    private Role role; // ADMIN , CUSTOMER , DELIVERY_BOY

    private boolean isAvailable=true; //applicable for deliver boy


    private LocalDate createdDate;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL , fetch = FetchType.EAGER)
    private List<Restaurant> restaurants = new ArrayList<>();



}
