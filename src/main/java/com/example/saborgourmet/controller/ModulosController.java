package com.example.saborgourmet.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ModulosController {

    /**
     * Redirige a la página de módulos disponibles según el rol del usuario
     */
    @GetMapping("/modulos")
    public String modulos(Authentication authentication, Model model) {
        String username = authentication.getName();
        
        // Obtener roles del usuario
        boolean isAdmin = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(auth -> auth.equals("ROLE_ADMIN"));
        
        boolean isMozo = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(auth -> auth.equals("ROLE_MOZO"));
        
        boolean isCocinero = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(auth -> auth.equals("ROLE_COCINERO"));
        
        boolean isCajero = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(auth -> auth.equals("ROLE_CAJERO"));
        
        model.addAttribute("username", username);
        model.addAttribute("isAdmin", isAdmin);
        model.addAttribute("isMozo", isMozo);
        model.addAttribute("isCocinero", isCocinero);
        model.addAttribute("isCajero", isCajero);
        
        return "modulos";
    }

    /**
     * Página de acceso denegado
     */
    @GetMapping("/acceso-denegado")
    public String accesoDenegado() {
        return "acceso-denegado";
    }
}
