package com.eventostec.api.controller;

import com.eventostec.api.domain.coupon.Coupon;
import com.eventostec.api.domain.coupon.CouponRequestDTO;
import com.eventostec.api.service.CouponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/coupon")
public class CouponController {

    @Autowired
    private CouponService couponService;

    @PostMapping("/event/{event_id}")
    public ResponseEntity<Coupon> create(@PathVariable("event_id") UUID event_id, // @PathVariable serve p captura valores q fazem parte do caminho do endpoint
                                         @RequestParam("code") String code,
                                         @RequestParam("discount") Integer discount,
                                         @RequestParam("valid") Long valid) {
        CouponRequestDTO couponRequestDTO = new CouponRequestDTO(code, discount, valid);
        Coupon newCoupon = this.couponService.createCoupon(event_id, couponRequestDTO);
        return ResponseEntity.ok(newCoupon);
    }

}
