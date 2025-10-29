package com.mumbaiE_com.Mapper;

import com.mumbaiE_com.DTO.ProductDto.ProductRequest;
import com.mumbaiE_com.DTO.ProductDto.ProductResponseDto;
import com.mumbaiE_com.DTO.ProductDto.VariantRequest;
import com.mumbaiE_com.DTO.ProductDto.VariantResponseDto;
import com.mumbaiE_com.Entity.Product;
import com.mumbaiE_com.Entity.Variant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "id", ignore = true) // ignore auto-generated id
    @Mapping(target = "variants", ignore = true) // handle manually for images
    Product toEntity(ProductRequest dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "product", ignore = true) // set later in service
    @Mapping(target = "imageUrls", ignore = true) // set after uploading
    Variant toEntity(VariantRequest dto);

    List<Variant> toVariantList(List<VariantRequest> dtos);


    @Mapping(source = "variants", target = "variants")
    ProductResponseDto toResponseDto(Product product);

    VariantResponseDto toVariantResponseDto(Variant variant);
}
