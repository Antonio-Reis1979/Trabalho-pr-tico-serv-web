package com.sisgecom.model;

public enum Categoria {
    FERRAMENTAS("Ferramentas"),
    ELETRODOMESTICOS("Eletrodomésticos"),
    JARDINAGEM("Jardinagem"),
    LIMPEZA("Limpeza"),
    CONSTRUCAO("Construção"),
    OUTROS("Outros");

    private final String descricao;

    Categoria(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
