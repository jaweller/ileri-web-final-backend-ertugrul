package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.EAGER) 
                                     
    @JoinColumn(name = "product_id")
    private Product product;

    private String productName;
    private Integer quantity;
    private Double price; // Satın alındığı andaki birim fiyatı

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    @JsonIgnore // JSON serileştirmede Order -> OrderItem -> Order döngüsünü engeller
    @ToString.Exclude // Lombok toString sonsuz döngüsünü engeller
    private Order order;
}