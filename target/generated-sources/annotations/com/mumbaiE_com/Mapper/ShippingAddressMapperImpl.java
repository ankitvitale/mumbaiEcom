package com.mumbaiE_com.Mapper;

import com.mumbaiE_com.DTO.AddressDto.ShippingAddressDto;
import com.mumbaiE_com.Entity.ShippingAddress;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-16T17:25:36+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class ShippingAddressMapperImpl implements ShippingAddressMapper {

    @Override
    public ShippingAddressDto toDto(ShippingAddress address) {
        if ( address == null ) {
            return null;
        }

        ShippingAddressDto shippingAddressDto = new ShippingAddressDto();

        shippingAddressDto.setId( address.getId() );
        shippingAddressDto.setFullName( address.getFullName() );
        shippingAddressDto.setStreet( address.getStreet() );
        shippingAddressDto.setCity( address.getCity() );
        shippingAddressDto.setState( address.getState() );
        shippingAddressDto.setZipCode( address.getZipCode() );
        shippingAddressDto.setCountry( address.getCountry() );
        shippingAddressDto.setPhoneNumber( address.getPhoneNumber() );

        return shippingAddressDto;
    }

    @Override
    public ShippingAddress toEntity(ShippingAddressDto dto) {
        if ( dto == null ) {
            return null;
        }

        ShippingAddress shippingAddress = new ShippingAddress();

        shippingAddress.setId( dto.getId() );
        shippingAddress.setFullName( dto.getFullName() );
        shippingAddress.setStreet( dto.getStreet() );
        shippingAddress.setCity( dto.getCity() );
        shippingAddress.setState( dto.getState() );
        shippingAddress.setZipCode( dto.getZipCode() );
        shippingAddress.setCountry( dto.getCountry() );
        shippingAddress.setPhoneNumber( dto.getPhoneNumber() );

        return shippingAddress;
    }

    @Override
    public void updateEntityFromDto(ShippingAddressDto dto, ShippingAddress entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getFullName() != null ) {
            entity.setFullName( dto.getFullName() );
        }
        if ( dto.getStreet() != null ) {
            entity.setStreet( dto.getStreet() );
        }
        if ( dto.getCity() != null ) {
            entity.setCity( dto.getCity() );
        }
        if ( dto.getState() != null ) {
            entity.setState( dto.getState() );
        }
        if ( dto.getZipCode() != null ) {
            entity.setZipCode( dto.getZipCode() );
        }
        if ( dto.getCountry() != null ) {
            entity.setCountry( dto.getCountry() );
        }
        if ( dto.getPhoneNumber() != null ) {
            entity.setPhoneNumber( dto.getPhoneNumber() );
        }
    }

    @Override
    public List<ShippingAddressDto> toDtoList(List<ShippingAddress> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ShippingAddressDto> list = new ArrayList<ShippingAddressDto>( entities.size() );
        for ( ShippingAddress shippingAddress : entities ) {
            list.add( toDto( shippingAddress ) );
        }

        return list;
    }
}
