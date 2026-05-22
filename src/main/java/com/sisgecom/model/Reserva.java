package com.sisgecom.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "reservas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ToString.Exclude
    @ManyToOne
    @JoinColumn(name = "item_id", nullable = false)
    private Item item;

    @ToString.Exclude
    @ManyToOne
    @JoinColumn(name = "solicitante_id", nullable = false)
    private Usuario solicitante;

    @NotNull(message = "Data de retirada é obrigatória")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(nullable = false)
    private LocalDate dataRetirada;

    @NotNull(message = "Data de devolução é obrigatória")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(nullable = false)
    private LocalDate dataDevolucao;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusReserva status = StatusReserva.PENDENTE;

    @Size(max = 300)
    @Column(length = 300)
    private String observacao;

	public void setItem(Item buscarPorId) {
		// TODO Auto-generated method stub
		
	}

	public Object getDataRetirada() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getDataDevolucao() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getItem() {
		// TODO Auto-generated method stub
		return null;
	}
}
