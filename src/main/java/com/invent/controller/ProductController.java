package com.invent.controller;


import com.invent.dto.ProductDto;
import com.invent.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    //here is @RequiredArgsConstructor create the constructor at compile time with productservice
    // so inject operation is done through constructor injection
    private final ProductService productService;


    @PostMapping("/addProduct")
    public ResponseEntity<ProductDto> create(@Valid @RequestBody ProductDto productDto) {
        return ResponseEntity.ok(productService.createProduct(productDto));
    }


    @GetMapping("/getAllProducts")
    public ResponseEntity<List<ProductDto>> getAll() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

     // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(productService.getProduct(id));
    }

    // Update
    @PutMapping("/{id}/updatedProduct")
    public ResponseEntity<ProductDto> update(@PathVariable("id") Long id, @Valid @RequestBody ProductDto productDto) {
        return ResponseEntity.ok(productService.updateProduct(id, productDto));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted Succcessfully which is id "+id);
    }

    @DeleteMapping("/delete-all")
    public ResponseEntity<String> deleteAll() {
        productService.deleteAllProducts();
        return ResponseEntity.ok("All Products are removed");
    }

    //  Increase stock
    @PostMapping("/{id}/increase-stock")
    public ResponseEntity<ProductDto> increaseStock(@PathVariable("id") Long id, @RequestParam("amount") int amount) {
        return ResponseEntity.ok(productService.increaseStock(id, amount));
    }

    // Decrease stock
    @PostMapping("/{id}/decrease-stock")
    public ResponseEntity<ProductDto> decreaseStock(@PathVariable("id") Long id, @RequestParam("amount") int amount) {
        return ResponseEntity.ok(productService.decreaseStock(id, amount));
    }
}

