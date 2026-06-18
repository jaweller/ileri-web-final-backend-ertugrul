package com.example.demo.controller;

import com.example.demo.entity.Question;
import com.example.demo.service.QuestionService;
import com.example.demo.repository.QuestionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*")
public class QuestionController {

    private final QuestionService questionService;
    private final QuestionRepository questionRepository;

    public QuestionController(QuestionService questionService, QuestionRepository questionRepository) {
        this.questionService = questionService;
        this.questionRepository = questionRepository;
    }

    // Kullanıcı İşlemi: Ürüne soru sorma -> POST /api/questions/10
    @PostMapping("/{productId}")
    public ResponseEntity<Question> addQuestion(@PathVariable Long productId, @RequestBody Question question,
            Principal principal) {
        question.setUserName(principal.getName());
        return ResponseEntity.ok(questionService.addQuestion(productId, question));
    }

    // Herkese Açık: Ürünün sorularını listeleme -> GET /api/questions/10
    @GetMapping("/{productId}")
    public ResponseEntity<List<Question>> getQuestionsByProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(questionService.getQuestionsByProduct(productId));
    }

    // Admin Korumalı: Soruya cevap verme / cevabı güncelleme -> POST
    // /api/questions/1/reply
    @PostMapping("/{questionId}/reply")
    public ResponseEntity<Question> answerToQuestion(@PathVariable Long questionId,
            @RequestBody Map<String, String> requestBody) {
        String answerText = requestBody.get("answer");

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Soru bulunamadı! ID: " + questionId));

        question.setAdminAnswer(answerText);
        Question updatedQuestion = questionRepository.save(question);

        return ResponseEntity.ok(updatedQuestion);
    }
}