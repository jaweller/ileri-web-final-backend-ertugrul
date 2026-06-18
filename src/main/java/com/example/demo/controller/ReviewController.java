package com.example.demo.controller;

import com.example.demo.entity.Review;
import com.example.demo.service.ReviewService;
import com.example.demo.repository.ReviewRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    private final ReviewService reviewService;
    private final ReviewRepository reviewRepository;

    // Constructor injection ile repository'i de dahil ediyoruz
    public ReviewController(ReviewService reviewService, ReviewRepository reviewRepository) {
        this.reviewService = reviewService;
        this.reviewRepository = reviewRepository;
    }

    // Kullanıcı İşlemi: Belli bir ürüne yorum ekleme -> POST /api/reviews/1
    @PostMapping("/{productId}")
    public ResponseEntity<Review> addReview(@PathVariable Long productId, @RequestBody Review review,
            Principal principal) {
        // Güvenlik: Yorum sahibinin mailini el ile değil token güvencesiyle alıyoruz
        review.setUserName(principal.getName()); // entity alan adınıza göre setUserEmail de olabilir
        return ResponseEntity.ok(reviewService.addReview(productId, review));
    }

    // Herkese Açık: Bir ürünün tüm yorumlarını listeleme -> GET /api/reviews/1
    @GetMapping("/{productId}")
    public ResponseEntity<List<Review>> getReviewsByProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(reviewService.getReviewsByProduct(productId));
    }

    @PostMapping("/{reviewId}/reply")
    public ResponseEntity<Review> replyToReview(@PathVariable Long reviewId,
            @RequestBody Map<String, String> requestBody) {
        String replyText = requestBody.get("reply");

        // Veritabanından ilgili yorumu çekiyoruz
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Yorum bulunamadı: " + reviewId));

        // Yanıtı setleyip kaydediyoruz
        review.setAdminReply(replyText);
        Review updatedReview = reviewRepository.save(review);

        return ResponseEntity.ok(updatedReview);
    }
}