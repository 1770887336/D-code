package com.takeout.backend.controller;

import com.takeout.backend.entity.Order;
import com.takeout.backend.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    @GetMapping
    public List<Order> list(@RequestParam(defaultValue = "1") Long userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    @PostMapping
    public Map<String, Object> create(@RequestBody Map<String, Object> body) {
        Order order = new Order();
        order.setUserId(1L);
        order.setShopId(Long.valueOf(body.get("shopId").toString()));
        order.setTotalPrice(400);
        order.setStatus(1);
        order.setAddress(body.get("address").toString());
        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());
        orderRepository.save(order);

        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        Map<String, Object> data = new HashMap<>();
        data.put("id", order.getId());
        data.put("status", 1);
        data.put("totalPrice", 400);
        result.put("data", data);
        return result;
    }

    @PutMapping("/{id}/accept")
    public Map<String, Object> accept(@PathVariable Long id) {
        Order order = orderRepository.findById(id).orElseThrow();
        order.setStatus(2);
        order.setUpdatedAt(LocalDateTime.now());
        orderRepository.save(order);

        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "接单成功");
        return result;
    }

    @PutMapping("/{id}/complete")
    public Map<String, Object> complete(@PathVariable Long id) {
        Order order = orderRepository.findById(id).orElseThrow();
        order.setStatus(5);
        order.setUpdatedAt(LocalDateTime.now());
        orderRepository.save(order);

        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "订单已完成");
        return result;
    }
}