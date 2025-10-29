package com.mumbaiE_com.Mapper;

import com.mumbaiE_com.DTO.ProductDto.ProductRequest;
import com.mumbaiE_com.DTO.ProductDto.ProductResponseDto;
import com.mumbaiE_com.DTO.ProductDto.VariantRequest;
import com.mumbaiE_com.DTO.ProductDto.VariantResponseDto;
import com.mumbaiE_com.Entity.Product;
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
public class ProductMapperImpl implements ProductMapper {

    @Override
    public Product toEntity(ProductRequest dto) {
        if ( dto == null ) {
            return null;
        }

        Product product = new Product();

        product.setName( dto.getName() );
        product.setDescription( dto.getDescription() );
        product.setCategory( dto.getCategory() );
        product.setPickupLocation( dto.getPickupLocation() );

        return product;
    }

    @Override
    public Variant toEntity(VariantRequest dto) {
        if ( dto == null ) {
            return null;
        }

        Variant variant = new Variant();

        variant.setColor( dto.getColor() );
        variant.setPrice( dto.getPrice() );
        variant.setQty( dto.getQty() );
        variant.setSize( dto.getSize() );

        return variant;
    }

    @Override
    public List<Variant> toVariantList(List<VariantRequest> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Variant> list = new ArrayList<Variant>( dtos.size() );
        for ( VariantRequest variantRequest : dtos ) {
            list.add( toEntity( variantRequest ) );
        }

        return list;
    }

    @Override
    public ProductResponseDto toResponseDto(Product product) {
        if ( product == null ) {
            return null;
        }

        List<VariantResponseDto> variants = null;
        Long id = null;
        String name = null;
        String description = null;
        String category = null;
        String pickupLocation = null;

        variants = variantListToVariantResponseDtoList( product.getVariants() );
        id = product.getId();
        name = product.getName();
        description = product.getDescription();
        category = product.getCategory();
        pickupLocation = product.getPickupLocation();

        ProductResponseDto productResponseDto = new ProductResponseDto( id, name, description, category, pickupLocation, variants );

        return productResponseDto;
    }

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

        double discountedPrice = 0.0d;

        VariantResponseDto variantResponseDto = new VariantResponseDto( id, color, price, discountedPrice, qty, size, imageUrls );

        return variantResponseDto;
    }

    protected List<VariantResponseDto> variantListToVariantResponseDtoList(List<Variant> list) {
        if ( list == null ) {
            return null;
        }

        List<VariantResponseDto> list1 = new ArrayList<VariantResponseDto>( list.size() );
        for ( Variant variant : list ) {
            list1.add( toVariantResponseDto( variant ) );
        }

        return list1;
    }
}
