package com.example.ecom.controller;

import com.example.ecom.payload.CreateOrderRequest;
import com.example.ecom.payload.OrderResponseDTO;
import com.example.ecom.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")   // optional if global CORS is not set
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // ==================================================
    // PLACE ORDER  (POST /api/orders)
    // ==================================================
    @PostMapping
    public OrderResponseDTO placeOrder(
            Authentication authentication,
            @RequestBody CreateOrderRequest request) {

        return orderService.createOrder(authentication.getName(), request);
    }

    // ==================================================
    // GET MY ORDERS  (GET /api/orders)
    // ==================================================
    @GetMapping
    public List<OrderResponseDTO> getMyOrders(Authentication authentication) {

        return orderService.getOrdersByUsername(authentication.getName());
    }
}
