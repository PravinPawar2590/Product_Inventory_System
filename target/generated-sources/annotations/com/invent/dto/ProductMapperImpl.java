package com.invent.dto;

import com.invent.model.Product;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-05T08:47:48+0530",
    comments = "version: 1.6.0, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public ProductDto toDto(Product product) {
        if ( product == null ) {
            return null;
        }

        ProductDto.ProductDtoBuilder productDto = ProductDto.builder();

        productDto.productName( product.getName() );
        productDto.id( product.getId() );
        productDto.description( product.getDescription() );
        if ( product.getStockQuantity() != null ) {
            productDto.stockQuantity( product.getStockQuantity().intValue() );
        }

        return productDto.build();
    }

    @Override
    public Product toEntity(ProductDto dto) {
        if ( dto == null ) {
            return null;
        }

        Product.ProductBuilder product = Product.builder();

        product.name( dto.getProductName() );
        product.id( dto.getId() );
        product.description( dto.getDescription() );
        if ( dto.getStockQuantity() != null ) {
            product.stockQuantity( dto.getStockQuantity().longValue() );
        }

        return product.build();
    }

    @Override
    public List<ProductDto> toDtoList(List<Product> products) {
        if ( products == null ) {
            return null;
        }

        List<ProductDto> list = new ArrayList<ProductDto>( products.size() );
        for ( Product product : products ) {
            list.add( toDto( product ) );
        }

        return list;
    }
}
