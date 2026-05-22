package com.sisgecom.controller;

import com.sisgecom.model.Reserva;
import com.sisgecom.service.ItemService;
import com.sisgecom.service.ReservaService;
import com.sisgecom.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reservas")
@RequiredArgsConstructor
public class ReservaController {

    private final ReservaService reservaService = new ReservaService();
    private final ItemService itemService = new ItemService();
    private final UsuarioService usuarioService = new UsuarioService();

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("reservas", reservaService.listarTodas());
        return "reserva/lista";
    }

    @GetMapping("/nova")
    public String novaForm(@RequestParam(required = false) Long itemId, Model model) {
        Reserva reserva = new Reserva();
        if (itemId != null) {
            reserva.setItem(itemService.buscarPorId(itemId));
        }
        model.addAttribute("reserva", reserva);
        model.addAttribute("itens", itemService.listarDisponiveis());
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "reserva/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute Reserva reserva,
                         BindingResult result,
                         Model model,
                         RedirectAttributes attrs) {
        if (result.hasErrors()) {
            model.addAttribute("itens", itemService.listarDisponiveis());
            model.addAttribute("usuarios", usuarioService.listarTodos());
            return "reserva/form";
        }
        try {
            reservaService.salvar(reserva);
            attrs.addFlashAttribute("sucesso", "Reserva realizada com sucesso! Aguardando aprovação.");
        } catch (RuntimeException e) {
            attrs.addFlashAttribute("erro", e.getMessage());
            return "redirect:/reservas/nova";
        }
        return "redirect:/reservas";
    }

    @GetMapping("/aprovar/{id}")
    public String aprovar(@PathVariable Long id, RedirectAttributes attrs) {
        reservaService.aprovar(id);
        attrs.addFlashAttribute("sucesso", "Reserva aprovada!");
        return "redirect:/reservas";
    }

    @GetMapping("/devolver/{id}")
    public String devolver(@PathVariable Long id, RedirectAttributes attrs) {
        reservaService.registrarDevolucao(id);
        attrs.addFlashAttribute("sucesso", "Devolução registrada! Item disponível novamente.");
        return "redirect:/reservas";
    }

    @GetMapping("/cancelar/{id}")
    public String cancelar(@PathVariable Long id, RedirectAttributes attrs) {
        reservaService.cancelar(id);
        attrs.addFlashAttribute("sucesso", "Reserva cancelada.");
        return "redirect:/reservas";
    }
}
