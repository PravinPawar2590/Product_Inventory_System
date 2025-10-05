package com.invent.service;

import com.invent.dto.ProductDto;
import com.invent.dto.ProductMapper;

import com.invent.exception.IdNotFoundException;
import com.invent.exception.InsufficientStockException;
import com.invent.model.Product;
import com.invent.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;


    // create or save product
    public ProductDto createProduct(ProductDto productDto) {
        Product product = productMapper.toEntity(productDto);
        return productMapper.toDto(productRepository.save(product));
    }

     // get all products
    public List<ProductDto> getAllProducts() {
        return productMapper.toDtoList(productRepository.findAll());
    }

    // get product by id
    public ProductDto getProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IdNotFoundException("Product with id " + id + " not found"));
        return productMapper.toDto(product);
    }

    // updating product
    public ProductDto updateProduct(Long id, ProductDto productDto) {
        Product product1 = productRepository.findById(id)
                .orElseThrow(() -> new IdNotFoundException("Product with id " + id + " not found"));

        product1.setName(productDto.getProductName());
        product1.setDescription(productDto.getDescription());
        product1.setStockQuantity(Long.valueOf(productDto.getStockQuantity()));

        if (product1.getStockQuantity() < 0) {
            throw new InsufficientStockException("Stock cannot be below zero");
        }

        return productMapper.toDto(productRepository.save(product1));
    }


    //delete the product or performing the remove operation
    public String deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new IdNotFoundException("Product with id " + id + " not found");
        }

        productRepository.deleteById(id);
        return "Product with ID " + id + " deleted successfully.";
    }

    //remove all products
    @DeleteMapping("/deleteAll")
    public String deleteAllProducts() {
        if (productRepository.count() == 0) {
            throw new IdNotFoundException("No products found to delete");
        }
         productRepository.deleteAll();
        return "All products are deleted";
    }

    // for increasing stock
    public ProductDto increaseStock(Long id, int amount) {
        if (amount <= 0) {
            throw new InsufficientStockException("Increase amount must be greater than zero");
        }

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IdNotFoundException("Product with id " + id + " not found"));

        product.setStockQuantity(product.getStockQuantity() + amount);
        return productMapper.toDto(productRepository.save(product));
    }


    // perform the decreasing operation
    public ProductDto decreaseStock(Long id, int amount) {
        if (amount <= 0) {
            throw new InsufficientStockException("Decrease amount must be greater than zero");
        }

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IdNotFoundException("Product with id " + id + " not found"));

        if (product.getStockQuantity() < amount) {
            throw new InsufficientStockException("Insufficient stock: available "
                    + product.getStockQuantity()
                    + ", requested " + amount);
        }

        product.setStockQuantity(product.getStockQuantity() - amount);
        return productMapper.toDto(productRepository.save(product));
    }
}
