package com.mumbaiE_com.Mapper;

import com.mumbaiE_com.DTO.ProductDto.VariantResponseDto;
import com.mumbaiE_com.Entity.Variant;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-16T17:25:35+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class VariantMapperImpl implements VariantMapper {

    @Override
    public VariantResponseDto toVariantResponseDto(Variant variant) {
        if ( variant == null ) {
            return null;
        }

        Long id = null;
        String color = null;
        double price = 0.0d;
        int qty = 0;
        String size = null;
        List<String> imageUrls = null;

        id = variant.getId();
        color = variant.getColor();
        price = variant.getPrice();
        qty = variant.getQty();
        size = variant.getSize();
        List<String> list = variant.getImageUrls();
        if ( list != null ) {
            imageUrls = new ArrayList<String>( list );
        }

        double discountedPrice = variant.getPrice() * 0.9;

        VariantResponseDto variantResponseDto = new VariantResponseDto( id, color, price, discountedPrice, qty, size, imageUrls );

        return variantResponseDto;
    }

    @Override
    public List<VariantResponseDto> toVariantResponseDtos(List<Variant> variants) {
        if ( variants == null ) {
            return null;
        }

        List<VariantResponseDto> list = new ArrayList<VariantResponseDto>( variants.size() );
        for ( Variant variant : variants ) {
            list.add( toVariantResponseDto( variant ) );
        }

        return list;
    }
}
