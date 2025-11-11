package com.example.saborgourmet.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String[][] users = {
            {"admin", "password123"},
            {"mozo1", "mozo123"},
            {"cocinero1", "cocinero123"},
            {"cajero1", "cajero123"}
        };
        
        System.out.println("=== GENERADOR DE HASHES BCRYPT ===\n");
        System.out.println("Copia estos hashes en data.sql:\n");
        
        for (String[] user : users) {
            String username = user[0];
            String password = user[1];
            String encoded = encoder.encode(password);
            
            System.out.println("Usuario: " + username);
            System.out.println("Contraseña: " + password);
            System.out.println("Hash: " + encoded);
            
            // Verificar que funciona
            boolean matches = encoder.matches(password, encoded);
            System.out.println("Verificación: " + (matches ? "✓ Correcta" : "✗ Incorrecta"));
            System.out.println();
        }
        
        System.out.println("=== SQL PARA data.sql ===\n");
        System.out.println("INSERT IGNORE INTO usuario (username, password, nombre_completo, rol, estado) VALUES");
        
        for (int i = 0; i < users.length; i++) {
            String username = users[i][0];
            String password = users[i][1];
            String encoded = encoder.encode(password);
            
            String rol = getRol(username);
            String nombreCompleto = getNombreCompleto(username);
            
            String sql = String.format("('%s', '%s', '%s', '%s', 'activo')", 
                username, encoded, nombreCompleto, rol);
            
            if (i < users.length - 1) {
                System.out.println(sql + ",");
            } else {
                System.out.println(sql + ";");
            }
        }
    }
    
    private static String getRol(String username) {
        switch (username) {
            case "admin": return "ADMIN";
            case "mozo1": return "MOZO";
            case "cocinero1": return "COCINERO";
            case "cajero1": return "CAJERO";
            default: return "USER";
        }
    }
    
    private static String getNombreCompleto(String username) {
        switch (username) {
            case "admin": return "Administrador";
            case "mozo1": return "Juan Mozo";
            case "cocinero1": return "Carlos Cocinero";
            case "cajero1": return "María Cajera";
            default: return username;
        }
    }
}
