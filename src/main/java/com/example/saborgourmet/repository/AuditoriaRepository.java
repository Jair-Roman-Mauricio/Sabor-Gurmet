package com.example.saborgourmet.repository;

import com.example.saborgourmet.model.Auditoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditoriaRepository extends JpaRepository<Auditoria, Long> {
    List<Auditoria> findByEntidad(String entidad);
    List<Auditoria> findByUsuarioResponsable(String usuarioResponsable);
}
