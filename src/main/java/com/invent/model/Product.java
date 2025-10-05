package com.invent.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "product_inventory")
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //for mapping then db column to object -> @Column
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "product_name")
    private String name;
    private String description;
    @Column(name="stock_quantity")
    private Long stockQuantity;
}

