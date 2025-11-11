package com.example.saborgourmet.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "auditoria")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAuditoria;

    @Column(length = 50)
    private String entidad; // Cliente, Mesa, etc.

    @Column(length = 20)
    private String accion; // CREATE, UPDATE, DELETE

    private Long idRegistro; // ID del registro afectado

    @Column(columnDefinition = "TEXT")
    private String detalles; // Detalles de la acción

    @Column(length = 50)
    private String usuarioResponsable; // Usuario que realizó la acción

    private LocalDateTime fechaHora; // Fecha y hora de la acción
}
