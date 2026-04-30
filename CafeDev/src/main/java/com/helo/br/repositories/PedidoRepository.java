package com.helo.br.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.helo.br.entities.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
	List<Pedido> findByClienteNomeContainingIgnoreCase(String nome);
}