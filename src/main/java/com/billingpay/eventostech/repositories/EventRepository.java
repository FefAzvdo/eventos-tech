package com.billingpay.eventostech.repositories;

import com.billingpay.eventostech.domain.event.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

//JpaRepository<Event, UUID> => Tipo da entidade e tipo da PK
public interface EventRepository extends JpaRepository<Event, UUID> {
}
