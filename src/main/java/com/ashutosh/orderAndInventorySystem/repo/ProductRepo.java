package com.ashutosh.orderAndInventorySystem.repo;

import com.ashutosh.orderAndInventorySystem.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {
}
