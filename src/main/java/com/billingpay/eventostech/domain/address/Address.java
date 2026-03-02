package com.billingpay.eventostech.domain.address;

import com.billingpay.eventostech.domain.event.Event;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "address")
public class Address {
    @Id
    @GeneratedValue
    private UUID id;

    private String city;
    private String uf;

    //Um address só pode ter um evento
    //Um evento pode ter vários address (?)
    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;
}
