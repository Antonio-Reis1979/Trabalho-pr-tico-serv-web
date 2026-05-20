package com.sisgecom.repository;

import com.sisgecom.model.Categoria;
import com.sisgecom.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByCategoria(Categoria categoria);

    List<Item> findByDisponivelTrue();

    List<Item> findByCategoriaAndDisponivelTrue(Categoria categoria);

    @Query("SELECT i FROM Item i WHERE LOWER(i.nome) LIKE LOWER(CONCAT('%', :termo, '%')) " +
           "OR LOWER(i.descricao) LIKE LOWER(CONCAT('%', :termo, '%'))")
    List<Item> buscarPorTermo(@Param("termo") String termo);

    @Query("SELECT i FROM Item i WHERE i.disponivel = true AND " +
           "(LOWER(i.nome) LIKE LOWER(CONCAT('%', :termo, '%')) " +
           "OR LOWER(i.descricao) LIKE LOWER(CONCAT('%', :termo, '%')))")
    List<Item> buscarDisponiveisPorTermo(@Param("termo") String termo);
}
