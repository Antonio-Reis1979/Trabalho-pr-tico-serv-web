package com.sisgecom.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;

    @NotBlank(message = "E-mail é obrigatório")
    @Email(message = "E-mail inválido")
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @NotBlank(message = "Telefone é obrigatório")
    @Pattern(regexp = "\\(?\\d{2}\\)?[\\s-]?\\d{4,5}-?\\d{4}", message = "Telefone inválido")
    @Column(nullable = false, length = 20)
    private String telefone;

    @NotBlank(message = "Apartamento é obrigatório")
    @Column(nullable = false, length = 20)
    private String apartamento;

    @ToString.Exclude
    @OneToMany(mappedBy = "dono", cascade = CascadeType.ALL)
    private List<Item> itens;

    @ToString.Exclude
    @OneToMany(mappedBy = "solicitante", cascade = CascadeType.ALL)
    private List<Reserva> reservas;
}
