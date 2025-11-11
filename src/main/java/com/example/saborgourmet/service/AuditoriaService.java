package com.example.saborgourmet.service;

import com.example.saborgourmet.model.Auditoria;
import com.example.saborgourmet.repository.AuditoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuditoriaService {

    private final AuditoriaRepository auditoriaRepository;

    public AuditoriaService(AuditoriaRepository auditoriaRepository) {
        this.auditoriaRepository = auditoriaRepository;
    }

    public List<Auditoria> listarTodas() {
        return auditoriaRepository.findAll();
    }

    public List<Auditoria> listarPorEntidad(String entidad) {
        return auditoriaRepository.findByEntidad(entidad);
    }

    public List<Auditoria> listarPorUsuario(String usuarioResponsable) {
        return auditoriaRepository.findByUsuarioResponsable(usuarioResponsable);
    }
}
