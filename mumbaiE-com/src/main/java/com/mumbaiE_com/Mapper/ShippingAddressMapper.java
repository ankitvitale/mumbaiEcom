package com.mumbaiE_com.Mapper;

import com.mumbaiE_com.DTO.AddressDto.ShippingAddressDto;
import com.mumbaiE_com.Entity.ShippingAddress;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ShippingAddressMapper {
    ShippingAddressDto toDto(ShippingAddress address);
    ShippingAddress toEntity(ShippingAddressDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(ShippingAddressDto dto, @MappingTarget ShippingAddress entity);


    List<ShippingAddressDto> toDtoList(List<ShippingAddress> entities);
}