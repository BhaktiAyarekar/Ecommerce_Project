package com.example.ecom.service;

import com.example.ecom.model.*;
import com.example.ecom.payload.*;
import com.example.ecom.repository.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;
    private final UserRepository userRepo;

    public OrderService(OrderRepository orderRepo,
                        ProductRepository productRepo,
                        UserRepository userRepo) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
        this.userRepo = userRepo;
    }

    // ==================================================
    // CREATE ORDER  (POST /api/orders)
    // ==================================================
    public OrderResponseDTO createOrder(String username, CreateOrderRequest request) {

        // 🔹 Fetch logged-in user
        User user = userRepo.findByUsername(username);
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        // 🔹 Create Order entity
        Order order = new Order();
        order.setUser(user);
        order.setStatus("PLACED");

        List<OrderItem> orderItems = new ArrayList<>();
        List<OrderItemResponseDTO> responseItems = new ArrayList<>();

        for (OrderItemRequest itemReq : request.getItems()) {

            Product product = productRepo.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            // 🔹 Create OrderItem
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(itemReq.getQuantity());

            orderItems.add(item);

            // 🔹 Prepare response DTO item
            OrderItemResponseDTO resItem = new OrderItemResponseDTO();
            resItem.setProductId(product.getId());
            resItem.setProductName(product.getName());
            resItem.setQuantity(itemReq.getQuantity());
            resItem.setPrice(product.getPrice()); // ✅ set price from DB

            responseItems.add(resItem);
        }

        // 🔹 Attach items to order
        order.setOrderItems(orderItems);

        // 🔹 Save order
        Order savedOrder = orderRepo.save(order);

        // 🔹 Build response
        OrderResponseDTO response = new OrderResponseDTO();
        response.setOrderId(savedOrder.getId());
        response.setOrderDate(savedOrder.getOrderDate());
        response.setStatus(savedOrder.getStatus());
        response.setItems(responseItems);

        return response;
    }

    // ==================================================
    // GET MY ORDERS  (GET /api/orders)
    // ==================================================
    public List<OrderResponseDTO> getOrdersByUsername(String username) {

        // 🔹 Fetch logged-in user
        User user = userRepo.findByUsername(username);
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        List<Order> orders = orderRepo.findByUser(user);
        List<OrderResponseDTO> responseList = new ArrayList<>();

        for (Order order : orders) {

            List<OrderItemResponseDTO> items = new ArrayList<>();

            for (OrderItem item : order.getOrderItems()) {
                OrderItemResponseDTO dto = new OrderItemResponseDTO();
                dto.setProductId(item.getProduct().getId());
                dto.setProductName(item.getProduct().getName());
                dto.setQuantity(item.getQuantity());
                dto.setPrice(item.getProduct().getPrice()); // ✅ include price
                items.add(dto);
            }

            OrderResponseDTO response = new OrderResponseDTO();
            response.setOrderId(order.getId());
            response.setOrderDate(order.getOrderDate());
            response.setStatus(order.getStatus());
            response.setItems(items);

            responseList.add(response);
        }

        return responseList;
    }
}
