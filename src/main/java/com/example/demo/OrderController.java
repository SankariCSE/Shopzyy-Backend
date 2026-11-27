package com.example.demo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

    private final CustomerOrderRepository orderRepository;
    private final OrderItemRepository itemRepository;

    public OrderController(CustomerOrderRepository orderRepository,
                           OrderItemRepository itemRepository) {
        this.orderRepository = orderRepository;
        this.itemRepository = itemRepository;
    }

    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody OrderPayloadModel payload) {

        CustomerOrder order = new CustomerOrder();

        order.setCustomerName(payload.getCustomerName());
        order.setPhone(payload.getPhone());
        order.setAddress(payload.getAddress());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("Pending");

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemPayloadModel item : payload.getItems()) {

            BigDecimal itemTotal = item.getPrice().multiply(
                BigDecimal.valueOf(item.getQuantity())
            );

            total = total.add(itemTotal);
        }

        order.setTotalAmount(total);

        CustomerOrder savedOrder = orderRepository.save(order);

        for (OrderItemPayloadModel item : payload.getItems()) {

            OrderItem orderItem = new OrderItem();

            orderItem.setProductName(item.getProductName());
            orderItem.setPrice(item.getPrice());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setImage(item.getImage());
            orderItem.setCustomerOrder(savedOrder);

            itemRepository.save(orderItem);
        }

        return ResponseEntity.ok(savedOrder);
       
    }
     @GetMapping
public ResponseEntity<?> getAllOrders() {
    return ResponseEntity.ok(orderRepository.findAll());
}
@GetMapping("/{id}")
public ResponseEntity<?> getOrderById(@PathVariable Long id) {

    CustomerOrder order = orderRepository.findById(id).orElse(null);

    if (order == null) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok(order);
}

@PutMapping("/{id}/status")
public ResponseEntity<?> updateOrderStatus(
        @PathVariable Long id,
        @RequestBody Map<String, String> request) {

    CustomerOrder order = orderRepository.findById(id).orElse(null);

    if (order == null) {
        return ResponseEntity.notFound().build();
    }

    order.setStatus(request.get("status"));

    CustomerOrder updatedOrder = orderRepository.save(order);

    return ResponseEntity.ok(updatedOrder);
}
}