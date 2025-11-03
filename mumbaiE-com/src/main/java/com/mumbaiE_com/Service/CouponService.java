package com.mumbaiE_com.Service;

import com.mumbaiE_com.Entity.Coupon;
import com.mumbaiE_com.Repository.CouponRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CouponService {

    @Autowired
    private CouponRepository couponRepository;

    public Coupon createCoupon(Coupon coupon) {
        return couponRepository.save(coupon);
    }

    // GET ALL
    public List<Coupon> getAllCoupons() {
        return couponRepository.findAll();
    }

    // GET BY ID
    public Coupon getCouponById(Long id) {
        return couponRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Coupon not found with ID: " + id));
    }

    // UPDATE
    public Coupon updateCoupon(Long id, Coupon updatedCoupon) {
        Coupon coupon = getCouponById(id);
        coupon.setCode(updatedCoupon.getCode());
        coupon.setDiscountPercentage(updatedCoupon.getDiscountPercentage());
        coupon.setStartDate(updatedCoupon.getStartDate());
        coupon.setEndDate(updatedCoupon.getEndDate());
        coupon.setMinOrderAmount(updatedCoupon.getMinOrderAmount());
        coupon.setUsageLimit(updatedCoupon.getUsageLimit());
        coupon.setActive(updatedCoupon.isActive());
        return couponRepository.save(coupon);
    }

    // DELETE
    public void deleteCoupon(Long id) {
        Coupon coupon = getCouponById(id);
        couponRepository.delete(coupon);
    }
}
