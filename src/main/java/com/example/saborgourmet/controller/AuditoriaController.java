package com.example.saborgourmet.controller;

import com.example.saborgourmet.service.AuditoriaService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin/auditoria")
@PreAuthorize("hasRole('ADMIN')")
public class AuditoriaController {

    private final AuditoriaService auditoriaService;

    public AuditoriaController(AuditoriaService auditoriaService) {
        this.auditoriaService = auditoriaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("auditorias", auditoriaService.listarTodas());
        return "auditoria/listar";
    }

    @GetMapping("/por-entidad")
    public String listarPorEntidad(@RequestParam String entidad, Model model) {
        model.addAttribute("auditorias", auditoriaService.listarPorEntidad(entidad));
        model.addAttribute("entidad", entidad);
        return "auditoria/listar";
    }

    @GetMapping("/por-usuario")
    public String listarPorUsuario(@RequestParam String usuario, Model model) {
        model.addAttribute("auditorias", auditoriaService.listarPorUsuario(usuario));
        model.addAttribute("usuario", usuario);
        return "auditoria/listar";
    }
}
