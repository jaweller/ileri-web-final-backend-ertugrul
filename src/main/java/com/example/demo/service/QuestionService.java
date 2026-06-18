package com.example.demo.service;

import com.example.demo.entity.Product;
import com.example.demo.entity.Question;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.QuestionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final ProductRepository productRepository;

    public QuestionService(QuestionRepository questionRepository, ProductRepository productRepository) {
        this.questionRepository = questionRepository;
        this.productRepository = productRepository;
    }

    // Kullanıcı için: Ürüne soru ekleme
    public Question addQuestion(Long productId, Question question) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı! ID: " + productId));
        question.setProduct(product);
        return questionRepository.save(question);
    }

    // Ürünün tüm sorularını listeleme
    public List<Question> getQuestionsByProduct(Long productId) {
        return questionRepository.findByProductId(productId);
    }
}