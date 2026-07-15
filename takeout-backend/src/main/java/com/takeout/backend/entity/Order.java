package com.takeout.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "`order`")
@Data
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long shopId;
    private Integer totalPrice;
    private Integer status = 1;
    private String address;
    private BigDecimal lat;
    private BigDecimal lng;
    private String note;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}