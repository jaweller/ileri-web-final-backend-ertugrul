package com.example.demo.repository;

import com.example.demo.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // Kullanıcının geçmiş siparişlerini en yeni tarihten en eskiye doğru listeler
    List<Order> findByUserEmailOrderByOrderDateDesc(String userEmail);
}