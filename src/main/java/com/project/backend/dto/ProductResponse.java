package com.project.backend.dto;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class ProductResponse {

    private int id;
    private String title;
    private double price;
    private String description;
    private String category;
    private String image;
    private Rating rating;






}
