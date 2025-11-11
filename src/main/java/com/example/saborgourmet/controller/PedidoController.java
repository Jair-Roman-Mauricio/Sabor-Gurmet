package com.example.saborgourmet.controller;

import com.example.saborgourmet.model.Pedido;
import com.example.saborgourmet.model.Mesa;
import com.example.saborgourmet.service.PedidoService;
import com.example.saborgourmet.service.MesaService;
import com.example.saborgourmet.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/pedidos")
@PreAuthorize("hasAnyRole('MOZO', 'COCINERO')")
public class PedidoController {

    private final PedidoService pedidoService;
    private final MesaService mesaService;
    private final ClienteService clienteService;

    public PedidoController(PedidoService pedidoService, MesaService mesaService, ClienteService clienteService) {
        this.pedidoService = pedidoService;
        this.mesaService = mesaService;
        this.clienteService = clienteService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pedidos", pedidoService.listarTodos());
        return "pedidos/listar";
    }

    @GetMapping("/pendientes")
    public String listarPendientes(Model model) {
        model.addAttribute("pedidos", pedidoService.listarPendientes());
        return "pedidos/listar";
    }

    @GetMapping("/preparacion")
    public String listarEnPreparacion(Model model) {
        model.addAttribute("pedidos", pedidoService.listarEnPreparacion());
        return "pedidos/listar";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("pedido", new Pedido());
        model.addAttribute("mesas", mesaService.listarDisponibles());
        model.addAttribute("clientes", clienteService.listarTodos());
        return "pedidos/nuevo";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Pedido pedido, BindingResult result, 
                         Authentication authentication, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("mesas", mesaService.listarDisponibles());
            model.addAttribute("clientes", clienteService.listarTodos());
            return "pedidos/nuevo";
        }
        
        pedido.setUsuarioResponsable(authentication.getName());
        pedidoService.guardar(pedido);
        return "redirect:/pedidos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Pedido pedido = pedidoService.obtenerPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
        model.addAttribute("pedido", pedido);
        model.addAttribute("mesas", mesaService.listarTodas());
        model.addAttribute("clientes", clienteService.listarTodos());
        return "pedidos/editar";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id, @Valid @ModelAttribute Pedido pedido, 
                            BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("mesas", mesaService.listarTodas());
            model.addAttribute("clientes", clienteService.listarTodos());
            return "pedidos/editar";
        }
        pedido.setIdPedido(id);
        pedidoService.guardar(pedido);
        return "redirect:/pedidos";
    }

    @GetMapping("/cambiar-estado/{id}/{estado}")
    public String cambiarEstado(@PathVariable Long id, @PathVariable String estado, 
                               RedirectAttributes redirectAttributes) {
        try {
            pedidoService.cambiarEstado(id, estado);
            redirectAttributes.addFlashAttribute("mensaje", "Estado del pedido actualizado");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/pedidos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        pedidoService.eliminar(id);
        return "redirect:/pedidos";
    }
}
