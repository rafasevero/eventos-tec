package com.eventostec.api.domain.coupon;

import com.eventostec.api.domain.event.Event;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "coupon")
@Getter
@Setter
@NoArgsConstructor //cria um builder sem args
@AllArgsConstructor // cria um builder c todos os atributos como parametro, na ordem em q foram declarados

public class Coupon {

    @Id
    @GeneratedValue
    private UUID id;

    private String code;
    private Integer discount;
    private Date valid;

    @ManyToOne //um evento pode ter n cupons e 1 cupom pertence a 1 e somente 1 evento
    @JoinColumn(name = "event_id") //juntar na tabela event com o campo event_id
    private Event event;

}
