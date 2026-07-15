package com.takeout.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "dish")
@Data
public class Dish {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long shopId;
    private String name;
    private String image;
    private Integer price;
    private Integer stock = 999;
    private Integer status = 1;
    private Integer sort = 0;
}