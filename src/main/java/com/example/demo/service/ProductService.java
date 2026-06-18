package com.example.demo.service;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor Injection (Bağımlılık Enjeksiyonu)
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Tüm ürünleri getiren iş mantığı
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Yeni ürün ekleme (Admin için lazım olacak)
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Stok güncelleme (Ödevin 7. maddesi admin isteği)
    public Product updateStock(Long id, Integer newStock) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı!"));
        product.setStock(newStock);
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {

        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Silinmek istenen ürün bulunamadı! ID: " + id);
        }
        productRepository.deleteById(id);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı! ID: " + id));
    }

}