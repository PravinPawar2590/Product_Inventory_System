package com.invent.service;

import com.invent.dto.ProductDto;

import java.util.List;

public interface IProductService {
    // creating method for create new product data or adding
    public ProductDto createProduct(ProductDto productDto);

    //method for get all products
    List<ProductDto> getAllProducts();

    //method for getting the product by id
    ProductDto getProduct(Long id);

    //method for updating the existing the product
    ProductDto updateProduct(Long id, ProductDto productDto);

    //  method for delete product from warehouse
    String deleteproduct(Long id);

    //delete all products
    String deleteAllProducts();

    // increasing stock
    ProductDto increseStock(Long id, int amount);

    //Decreasing stock
    ProductDto decreaseStock(Long id, int amount);

}
