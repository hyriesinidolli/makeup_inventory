package com.example.makeupinventoryy;

import com.example.makeupinventoryy.Model.Category;
import com.example.makeupinventoryy.Model.Product;
import com.example.makeupinventoryy.Model.Supplier;
import com.example.makeupinventoryy.Repository.CategoryRepository;
import com.example.makeupinventoryy.Repository.ProductRepository;
import com.example.makeupinventoryy.Repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MakeupInventoryyApplication{
    public static void main(String[] args) {
        SpringApplication.run(MakeupInventoryyApplication.class, args);
    }

    @Bean
    CommandLineRunner run(CategoryRepository categoryRepository, SupplierRepository supplierRepository, ProductRepository productRepository) {
        return args -> {
            try {
                Category c = new Category();
                c.setName("Lipstick");
                categoryRepository.save(c);
                Supplier s = new Supplier();
                s.setName("MAC Cosmetics");
                s.setPhone("123-456-7890");
                supplierRepository.save(s);

                Product p = new Product();
                p.setName("Matte Lipstick");
                p.setPrice(25.0);
                p.setQuantity(1550);
                p.setCategory(c);
                p.setSupplier(s);
                productRepository.save(p);

                System.out.println("Category, Supplier and Product saved!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }
}

