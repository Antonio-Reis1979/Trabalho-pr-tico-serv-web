package com.sisgecom;

import com.sisgecom.model.Categoria;
import com.sisgecom.model.Item;
import com.sisgecom.model.Usuario;
import com.sisgecom.repository.ItemRepository;
import com.sisgecom.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository = null;
    private final ItemRepository itemRepository = null;

    @Override
    public void run(String... args) {
        // Usuários
        Usuario u1 = usuarioRepository.save(Usuario.builder()
                .nome("João Silva").email("joao@email.com")
                .telefone("(67) 99999-1111").apartamento("101").build());
        Usuario u2 = usuarioRepository.save(Usuario.builder()
                .nome("Maria Souza").email("maria@email.com")
                .telefone("(67) 99999-2222").apartamento("202").build());
        Usuario u3 = usuarioRepository.save(Usuario.builder()
                .nome("Carlos Lima").email("carlos@email.com")
                .telefone("(67) 99999-3333").apartamento("303").build());

        // Itens
        itemRepository.save(Item.builder().nome("Furadeira Bosch")
                .descricao("Furadeira de impacto 650W, com jogo de brocas")
                .categoria(Categoria.FERRAMENTAS).disponivel(true).dono(u1).build());
        itemRepository.save(Item.builder().nome("Escada Alumínio 6 degraus")
                .descricao("Escada articulada, suporta até 150kg")
                .categoria(Categoria.FERRAMENTAS).disponivel(true).dono(u1).build());
        itemRepository.save(Item.builder().nome("Pá de Jardinagem")
                .descricao("Conjunto com pá, rastelo e enxada")
                .categoria(Categoria.JARDINAGEM).disponivel(true).dono(u2).build());
        itemRepository.save(Item.builder().nome("Aspirador de Pó")
                .descricao("Aspirador 1400W, com todos os acessórios")
                .categoria(Categoria.ELETRODOMESTICOS).disponivel(true).dono(u2).build());
        itemRepository.save(Item.builder().nome("Serra Circular")
                .descricao("Serra circular 7¼\", ideal para madeira")
                .categoria(Categoria.CONSTRUCAO).disponivel(true).dono(u3).build());
        itemRepository.save(Item.builder().nome("Carrinho de Mão")
                .descricao("Carrinho de mão metálico, capacidade 80L")
                .categoria(Categoria.CONSTRUCAO).disponivel(true).dono(u3).build());
    }
}
