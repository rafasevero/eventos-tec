package com.eventostec.api.service;

import com.eventostec.api.domain.coupon.Coupon;
import com.eventostec.api.domain.coupon.CouponRequestDTO;
import com.eventostec.api.domain.event.Event;
import com.eventostec.api.repositories.CouponRepository;
import com.eventostec.api.repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
public class CouponService {

    @Autowired
    private CouponRepository repository;
    @Autowired
    private EventRepository eventRepository;

    public Coupon createCoupon(UUID event_id, CouponRequestDTO data){

        Event event = eventRepository.findById(event_id) //busca o evento pelo id
                .orElseThrow(() -> new RuntimeException("Even not found po"));

        Coupon newCoupon = new Coupon();
        newCoupon.setCode(data.code());
        newCoupon.setDiscount(data.discount());
        newCoupon.setValid(new Date(data.valid())); //transformando a data em timestamp

        newCoupon.setEvent(event);
        repository.save(newCoupon); //recupera o id

        return newCoupon;

    }
}
