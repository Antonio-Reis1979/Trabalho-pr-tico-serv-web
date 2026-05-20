package com.sisgecom.model;

public enum StatusReserva {
    PENDENTE("Pendente"),
    APROVADA("Aprovada"),
    DEVOLVIDO("Devolvido"),
    CANCELADA("Cancelada");

    private final String descricao;

    StatusReserva(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
