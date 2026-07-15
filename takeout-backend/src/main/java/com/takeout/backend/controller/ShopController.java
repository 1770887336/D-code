package com.takeout.backend.controller;

import com.takeout.backend.entity.Shop;
import com.takeout.backend.repository.ShopRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/shops")
@CrossOrigin
public class ShopController {

    private final ShopRepository shopRepository;

    public ShopController(ShopRepository shopRepository) {
        this.shopRepository = shopRepository;
    }

    @GetMapping
    public List<Shop> list(@RequestParam(required = false) Double lat,
                           @RequestParam(required = false) Double lng) {
        return shopRepository.findByStatusOrderByIdDesc(1);
    }
}