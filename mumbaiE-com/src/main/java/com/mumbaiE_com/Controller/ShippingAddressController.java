package com.mumbaiE_com.Controller;

import com.mumbaiE_com.DTO.AddressDto.ShippingAddressDto;
import com.mumbaiE_com.Service.ShippingAddressService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/Address")
public class ShippingAddressController {
    @Autowired
    private ShippingAddressService shippingAddressService;
    @PostMapping("/add")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<?> addShippingAddress(@RequestBody ShippingAddressDto addressDto,
                                                @AuthenticationPrincipal UserDetails userDetails) {
        try {
            return ResponseEntity.ok(shippingAddressService.addShippingAddress(addressDto, userDetails.getUsername()));
        } catch (EntityNotFoundException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }


    @PutMapping("/updateAddress/{addressId}")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<?> updateShippingAddress(@PathVariable Long addressId,
                                                   @RequestBody ShippingAddressDto addressDto,
                                                   @AuthenticationPrincipal UserDetails userDetails) {
        try {
            return ResponseEntity.ok(shippingAddressService.updateShippingAddress(addressId, addressDto, userDetails.getUsername()));
        } catch (EntityNotFoundException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    @GetMapping
    public List<ShippingAddressDto> getUserAddresses(@AuthenticationPrincipal UserDetails userDetails) {
        return shippingAddressService.getUserAddresses(userDetails.getUsername());
    }

    @DeleteMapping("/{id}")
    public String deleteAddress(@PathVariable Long id, @AuthenticationPrincipal UserDetails userDetails) {
        shippingAddressService.deleteAddress(id, userDetails.getUsername());
        return "Address deleted successfully";
    }

}
