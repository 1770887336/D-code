package com.takeout.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "shop")
@Data
public class Shop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long ownerId;
    private String name;
    private String logo;
    private String address;
    private BigDecimal lat;
    private BigDecimal lng;
    private Integer status = 1;
    private LocalDateTime createdAt;
}