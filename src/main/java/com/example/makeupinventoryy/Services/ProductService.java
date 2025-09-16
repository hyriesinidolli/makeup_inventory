package com.example.makeupinventoryy.Services;

import com.example.makeupinventoryy.Model.Product;
import com.example.makeupinventoryy.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Merr të gjitha produktet (pa pagination)
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Merr një produkt sipas ID
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // Ruaj ose përditëso një produkt
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Fshij një produkt
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // Pagination + sorting
    public Page<Product> getProductsPage(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return productRepository.findAll(pageable);
    }
}
