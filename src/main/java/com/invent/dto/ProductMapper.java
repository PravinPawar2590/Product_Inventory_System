package com.invent.dto;

import com.invent.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);

    // ✅ Explicit mappings to handle name ↔ productName difference
    @Mapping(target = "productName", source = "name")
    ProductDto toDto(Product product);

    @Mapping(target = "name", source = "productName")
    Product toEntity(ProductDto dto);

    List<ProductDto> toDtoList(List<Product> products);
}

