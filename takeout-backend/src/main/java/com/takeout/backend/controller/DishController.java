package com.takeout.backend.controller;

import com.takeout.backend.entity.Dish;
import com.takeout.backend.repository.DishRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/shops")
@CrossOrigin
public class DishController {

    private final DishRepository dishRepository;

    public DishController(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }

    @GetMapping("/{shopId}/dishes")
    public List<Dish> list(@PathVariable Long shopId) {
        return dishRepository.findByShopIdAndStatusOrderBySort(shopId, 1);
    }
}