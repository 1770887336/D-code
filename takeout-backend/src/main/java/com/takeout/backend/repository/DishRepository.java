package com.takeout.backend.repository;

import com.takeout.backend.entity.Dish;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DishRepository extends JpaRepository<Dish, Long> {
    List<Dish> findByShopIdAndStatusOrderBySort(Long shopId, Integer status);
}