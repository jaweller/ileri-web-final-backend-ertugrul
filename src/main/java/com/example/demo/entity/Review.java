package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "reviews")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userName;
    private String comment;
    private Integer rating;

    @Column(name = "admin_reply")
    private String adminReply; // Admin yanıtı için alan

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    @JsonIgnore // Sonsuz döngüyü engellemek için React'a giden JSON'da bu alanı gizliyoruz
    @ToString.Exclude // Lombok toString döngüsünü engellemek için
    private Product product;
}