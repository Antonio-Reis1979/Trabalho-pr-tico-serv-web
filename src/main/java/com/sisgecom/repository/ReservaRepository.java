package com.sisgecom.repository;

import com.sisgecom.model.Reserva;
import com.sisgecom.model.StatusReserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> findBySolicitanteId(Long solicitanteId);
    List<Reserva> findByItemId(Long itemId);
    List<Reserva> findByStatus(StatusReserva status);
    List<Reserva> findByItemIdAndStatus(Long itemId, StatusReserva status);
}
