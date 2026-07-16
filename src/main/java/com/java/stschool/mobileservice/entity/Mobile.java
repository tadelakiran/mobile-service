package com.java.stschool.mobileservice.entity;

import com.java.stschool.mobileservice.enums.Avialability;
import lombok.AllArgsConstructor;
import lombok.Builder;


@Builder
@AllArgsConstructor
public class Mobile {
    private  int id;
    private String company_name ;
    private String model;
    private float price;
    private int ram;
    private Avialability availbility;
    private int quantity;
}
