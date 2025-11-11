package com.example.saborgourmet.aspect;

import com.example.saborgourmet.model.Auditoria;
import com.example.saborgourmet.repository.AuditoriaRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class AuditingAspect {

    private final AuditoriaRepository auditoriaRepository;

    public AuditingAspect(AuditoriaRepository auditoriaRepository) {
        this.auditoriaRepository = auditoriaRepository;
    }

    @AfterReturning("@annotation(auditable)")
    public void auditarAccion(JoinPoint joinPoint, Auditable auditable) {
        try {
            // Obtener usuario autenticado
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String usuarioResponsable = authentication != null && authentication.isAuthenticated()
                    ? authentication.getName()
                    : "ANONIMO";

            // Obtener argumentos del método
            Object[] args = joinPoint.getArgs();
            Long idRegistro = null;
            String detalles = "";

            // Extraer ID del primer argumento si es Long o si el objeto tiene un ID
            if (args.length > 0) {
                if (args[0] instanceof Long) {
                    idRegistro = (Long) args[0];
                } else if (args[0] != null) {
                    // Intentar obtener el ID del objeto
                    try {
                        Object obj = args[0];
                        if (obj.getClass().getSimpleName().equals("Cliente")) {
                            idRegistro = (Long) obj.getClass().getMethod("getIdCliente").invoke(obj);
                        } else if (obj.getClass().getSimpleName().equals("Mesa")) {
                            idRegistro = (Long) obj.getClass().getMethod("getIdMesa").invoke(obj);
                        }
                    } catch (Exception e) {
                        // Ignorar si no se puede obtener el ID
                    }
                    detalles = args[0].toString();
                }
            }

            // Crear registro de auditoría
            Auditoria auditoria = Auditoria.builder()
                    .entidad(auditable.entidad())
                    .accion(auditable.accion())
                    .idRegistro(idRegistro)
                    .detalles(detalles)
                    .usuarioResponsable(usuarioResponsable)
                    .fechaHora(LocalDateTime.now())
                    .build();

            // Guardar en base de datos
            auditoriaRepository.save(auditoria);

        } catch (Exception e) {
            // Log del error pero no lanzar excepción para no afectar la operación
            System.err.println("Error al registrar auditoría: " + e.getMessage());
        }
    }
}
