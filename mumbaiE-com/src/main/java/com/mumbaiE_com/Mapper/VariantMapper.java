package com.mumbaiE_com.Mapper;

import com.mumbaiE_com.DTO.ProductDto.VariantResponseDto;
import com.mumbaiE_com.Entity.Variant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VariantMapper {

    @Mapping(target = "discountedPrice", expression = "java(variant.getPrice() * 0.9)") // apply 10% discount
    VariantResponseDto toVariantResponseDto(Variant variant);

    List<VariantResponseDto> toVariantResponseDtos(List<Variant> variants);
}