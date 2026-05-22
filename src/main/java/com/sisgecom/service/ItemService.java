package com.sisgecom.service;

import com.sisgecom.model.Categoria;
import com.sisgecom.model.Item;
import com.sisgecom.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ItemService {

    private final ItemRepository itemRepository = null;

    public List<Item> listarTodos() {
        return itemRepository.findAll();
    }

    public List<Item> listarDisponiveis() {
        return itemRepository.findByDisponivelTrue();
    }

    public List<Item> listarPorCategoria(Categoria categoria) {
        return itemRepository.findByCategoriaAndDisponivelTrue(categoria);
    }

    public List<Item> buscar(String termo) {
        if (termo == null || termo.isBlank()) return listarDisponiveis();
        return itemRepository.buscarDisponiveisPorTermo(termo);
    }

    public Item buscarPorId(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item não encontrado: " + id));
    }

    public Item salvar(Item item) {
        return itemRepository.save(item);
    }

    public void excluir(Long id) {
        itemRepository.deleteById(id);
    }

    public void atualizarDisponibilidade(Long id, boolean disponivel) {
        Item item = buscarPorId(id);
        item.setDisponivel(disponivel);
        itemRepository.save(item);
    }
}
