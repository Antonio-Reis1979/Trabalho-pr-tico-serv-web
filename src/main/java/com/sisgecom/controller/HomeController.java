package com.sisgecom.controller;

import com.sisgecom.model.Categoria;
import com.sisgecom.service.ItemService;
import com.sisgecom.service.ReservaService;
import com.sisgecom.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final ItemService itemService = new ItemService();
    private final UsuarioService usuarioService = new UsuarioService();
    private final ReservaService reservaService = new ReservaService();

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalItens", itemService.listarTodos().size());
        model.addAttribute("totalDisponiveis", itemService.listarDisponiveis().size());
        model.addAttribute("totalUsuarios", usuarioService.listarTodos().size());
        model.addAttribute("totalReservas", reservaService.listarTodas().size());
        model.addAttribute("itensMaisRecentes", itemService.listarDisponiveis());
        model.addAttribute("categorias", Categoria.values());
        return "index";
    }
}
