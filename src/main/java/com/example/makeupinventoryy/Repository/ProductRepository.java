package com.example.makeupinventoryy.Repository;

import com.example.makeupinventoryy.Model.Product;
import com.example.makeupinventoryy.Model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findBySupplier(Supplier supplier);
}
