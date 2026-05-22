package com.sisgecom.service;

import com.sisgecom.model.Reserva;
import com.sisgecom.model.StatusReserva;
import com.sisgecom.repository.ReservaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservaService {

    private final ReservaRepository reservaRepository = null;
    private final ItemService itemService = new ItemService();

    public List<Reserva> listarTodas() {
        return reservaRepository.findAll();
    }

    public Reserva buscarPorId(Long id) {
        return reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva não encontrada: " + id));
    }

    public Reserva salvar(Reserva reserva) {
        if (reserva.getDataDevolucao().isBefore(reserva.getDataRetirada())) {
            throw new RuntimeException("Data de devolução deve ser após a data de retirada");
        }
        if (!reserva.getItem().isDisponivel()) {
            throw new RuntimeException("Item não está disponível para reserva");
        }
        reserva.setStatus(StatusReserva.PENDENTE);
        itemService.atualizarDisponibilidade(reserva.getItem().getId(), false);
        return reservaRepository.save(reserva);
    }

    public void aprovar(Long id) {
        Reserva reserva = buscarPorId(id);
        reserva.setStatus(StatusReserva.APROVADA);
        reservaRepository.save(reserva);
    }

    public void registrarDevolucao(Long id) {
        Reserva reserva = buscarPorId(id);
        reserva.setStatus(StatusReserva.DEVOLVIDO);
        itemService.atualizarDisponibilidade(reserva.getItem().getId(), true);
        reservaRepository.save(reserva);
    }

    public void cancelar(Long id) {
        Reserva reserva = buscarPorId(id);
        reserva.setStatus(StatusReserva.CANCELADA);
        itemService.atualizarDisponibilidade(reserva.getItem().getId(), true);
        reservaRepository.save(reserva);
    }
}
