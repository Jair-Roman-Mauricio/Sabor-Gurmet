package com.example.saborgourmet.service;

import com.example.saborgourmet.aspect.Auditable;
import com.example.saborgourmet.model.Pedido;
import com.example.saborgourmet.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public List<Pedido> listarPorEstado(String estado) {
        return pedidoRepository.findByEstado(estado);
    }

    public List<Pedido> listarPendientes() {
        return pedidoRepository.findByEstado("pendiente");
    }

    public List<Pedido> listarEnPreparacion() {
        return pedidoRepository.findByEstado("preparando");
    }

    @Auditable(entidad = "Pedido", accion = "CREATE")
    public Pedido guardar(Pedido pedido) {
        if (pedido.getFechaPedido() == null) {
            pedido.setFechaPedido(LocalDateTime.now());
        }
        if (pedido.getEstado() == null) {
            pedido.setEstado("pendiente");
        }
        return pedidoRepository.save(pedido);
    }

    public Optional<Pedido> obtenerPorId(Long id) {
        return pedidoRepository.findById(id);
    }

    @Transactional
    public Pedido cambiarEstado(Long idPedido, String nuevoEstado) {
        Pedido pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
        
        pedido.setEstado(nuevoEstado);
        
        if ("entregado".equals(nuevoEstado)) {
            pedido.setFechaEntrega(LocalDateTime.now());
        }
        
        return pedidoRepository.save(pedido);
    }

    @Auditable(entidad = "Pedido", accion = "DELETE")
    public void eliminar(Long id) {
        pedidoRepository.deleteById(id);
    }
}
