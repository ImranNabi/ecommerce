package com.project.ecommerce.controller;

import com.project.ecommerce.dto.CreateOrderRequest;
import com.project.ecommerce.dto.OrderCreated;
import com.project.ecommerce.entity.Order;
import com.project.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;
    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequest orderRequest){
        OrderCreated orderCreated=orderService.createOrder(orderRequest);
        return ResponseEntity.ok().body(orderCreated);
    }
    @GetMapping("/{referenceId}")
    public ResponseEntity<?>getOrder(@PathVariable String referenceId){
        Order order=orderService.getOrder(referenceId);
        return ResponseEntity.ok().body(order);
    }
}
