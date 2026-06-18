package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userEmail; // Satın alan kişi (Firebase'den gelen)
    private Double totalAmount; // Siparişin toplam sepet tutarı
    private LocalDateTime orderDate = LocalDateTime.now(); // Satın alma tarihi

    // Bir sipariş birden fazla sipariş kalemi (ürün) içerebilir
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<OrderItem> items = new ArrayList<>();

    // Yardımcı metot: İlişkiyi iki taraflı da bağlamak için
    public void addOrderItem(OrderItem item) {
        items.add(item);
        item.setOrder(this);
    }
}