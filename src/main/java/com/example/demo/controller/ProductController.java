package com.example.demo.controller;

import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Herkese Açık: Tüm ürünleri listeleme (Yorumlar EAGER yükleme ile otomatik
    // içinde gelir)
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // Admin Korumalı: Admin için Stok Değiştirme (Ödev Madde 7)
    @PutMapping("/{id}/stock")
    public ResponseEntity<Product> updateStock(@PathVariable Long id, @RequestParam Integer stock) {
        return ResponseEntity.ok(productService.updateStock(id, stock));
    }

    // Admin Korumalı: Admin için Ürün Ekleme (Ödev Madde 7)
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productService.saveProduct(product));
    }

    // Admin Korumalı: Tüm Ürün Bilgilerini Güncelleme (Formdan gelen istekler için)
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        // İyimser kilitlenme (Optimistic Locking) hatasını önlemek için URL'den gelen
        // id setlenir
        productDetails.setId(id);
        Product updatedProduct = productService.saveProduct(productDetails);
        return ResponseEntity.ok(updatedProduct);
    }

    // Admin Korumalı: Ürün Silme (React panelindeki Silme butonu için şart)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id); // Service katmanında deleteById çalıştıran metodunuz
        return ResponseEntity.noContent().build();
    }

    // Herkese Açık: ID'ye göre tek bir ürünün detayını getirme
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        // productService içinde getProductById veya findById metodunun olduğunu
        // varsayıyorum
        return ResponseEntity.ok(productService.getProductById(id));
    }
}