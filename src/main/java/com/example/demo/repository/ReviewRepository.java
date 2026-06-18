package com.example.demo.repository;
import com.example.demo.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    // Bir ürüne ait tüm yorumları getirmek için özel sorgu metodu
    List<Review> findByProductId(Long productId);
}