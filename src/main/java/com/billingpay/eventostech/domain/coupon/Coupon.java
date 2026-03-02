package com.billingpay.eventostech.domain.coupon;

import com.billingpay.eventostech.domain.event.Event;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Table(name = "coupon")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Coupon {
    @Id
    @GeneratedValue
    private UUID id;

    private String code;
    private Integer discount;
    private Date valid;

    //Um cupon só pode ter um evento
    //Um evento pode ter vários cupons
    @ManyToOne
    @JoinColumn(name = "event_id") //Relacionamento do coupon com o evento
    private Event event; //FK
}
