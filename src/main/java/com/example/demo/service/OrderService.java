package com.example.demo.service;

import com.example.demo.entity.Order;
import com.example.demo.entity.OrderItem;
import com.example.demo.entity.Product;
import com.example.demo.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Geçmiş Siparişleri Getir
    public List<Order> getOrdersByUserEmail(String email) {
        return orderRepository.findByUserEmailOrderByOrderDateDesc(email);
    }

    // Yeni Sipariş Oluştur ve Kaydet
    @Transactional
    public Order createOrder(Order orderRequest) {
        Order order = new Order();
        order.setUserEmail(orderRequest.getUserEmail());
        order.setOrderDate(LocalDateTime.now());
        double calculatedTotal = 0.0;
        // Gelen order_items listesini dönüp siparişe bağlıyoruz
        for (OrderItem item : orderRequest.getItems()) {
            OrderItem orderItem = new OrderItem();
            Product product = new Product();
            product.setId(item.getProduct().getId());
            orderItem.setProduct(product);

            orderItem.setProductName(item.getProductName());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(item.getPrice());

            calculatedTotal += item.getPrice() * item.getQuantity();
            order.addOrderItem(orderItem);
        }

        order.setTotalAmount(calculatedTotal);
        return orderRepository.save(order);
    }
}