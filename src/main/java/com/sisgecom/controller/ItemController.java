package com.sisgecom.controller;

import com.sisgecom.model.Categoria;
import com.sisgecom.model.Item;
import com.sisgecom.service.ItemService;
import com.sisgecom.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/itens")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService = new ItemService();
    private final UsuarioService usuarioService = new UsuarioService();

    @GetMapping
    public String listar(@RequestParam(required = false) String categoria,
                         @RequestParam(required = false) String busca,
                         Model model) {
        if (busca != null && !busca.isBlank()) {
            model.addAttribute("itens", itemService.buscar(busca));
            model.addAttribute("busca", busca);
        } else if (categoria != null && !categoria.isBlank()) {
            Categoria cat = Categoria.valueOf(categoria);
            model.addAttribute("itens", itemService.listarPorCategoria(cat));
            model.addAttribute("categoriaAtiva", cat);
        } else {
            model.addAttribute("itens", itemService.listarDisponiveis());
        }
        model.addAttribute("categorias", Categoria.values());
        return "item/lista";
    }

    @GetMapping("/novo")
    public String novoForm(Model model) {
        model.addAttribute("item", new Item());
        model.addAttribute("categorias", Categoria.values());
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "item/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute Item item,
                         BindingResult result,
                         Model model,
                         RedirectAttributes attrs) {
        if (result.hasErrors()) {
            model.addAttribute("categorias", Categoria.values());
            model.addAttribute("usuarios", usuarioService.listarTodos());
            return "item/form";
        }
        itemService.salvar(item);
        attrs.addFlashAttribute("sucesso", "Item salvo com sucesso!");
        return "redirect:/itens";
    }

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Long id, Model model) {
        model.addAttribute("item", itemService.buscarPorId(id));
        model.addAttribute("categorias", Categoria.values());
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "item/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, RedirectAttributes attrs) {
        try {
            itemService.excluir(id);
            attrs.addFlashAttribute("sucesso", "Item removido com sucesso!");
        } catch (Exception e) {
            attrs.addFlashAttribute("erro", "Não foi possível remover o item.");
        }
        return "redirect:/itens";
    }
}
