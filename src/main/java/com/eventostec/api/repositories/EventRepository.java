package com.eventostec.api.repositories;

import com.eventostec.api.domain.event.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

                                        // JpaRepository<Tipo da Entidade, Tipo do ID da Entidade>
public interface EventRepository extends JpaRepository<Event, UUID> {
    //O JpaRepository transforma métodos Java em comandos SQL automaticamente (ex: findByTitle vira SELECT * FROM...)
}
