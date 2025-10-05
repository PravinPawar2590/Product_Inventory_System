package com.invent.constant;

import com.fasterxml.jackson.databind.ser.Serializers;

public class ApiEndpoints {

    private ApiEndpoints() {} // prevent instantiation

    public static final String BASE_API = "/api/products";

    // Product Module
    public static final String ADD_PRODUCT = BASE_API + "/addProduct";
    public static final String All_PRODUCT=BASE_API+"/getAllProducts";
    public static final String PRODUCT_BY_ID = BASE_API + "/{id}";
    public static final String UPDATE_PRODUCT= BASE_API+"/{id}/updatedProduct";
    public static final String DELETE_PRODUCT=BASE_API+"/{id}";
    public static final String DELETE_ALLPRODUCT=BASE_API+"{delete-all}";
    public static final String INCREASE_STOCK = PRODUCT_BY_ID + "/increase-stock";
    public static final String DECREASE_STOCK = PRODUCT_BY_ID + "/decrease-stock";



}
