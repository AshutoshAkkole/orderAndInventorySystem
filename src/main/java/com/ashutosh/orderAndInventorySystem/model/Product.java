package com.ashutosh.orderAndInventorySystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Entity
@NoArgsConstructor
@Data
@Component

public class Product {

    @Id
    Integer id;
    String name;
    int stock;
    int price;
}
