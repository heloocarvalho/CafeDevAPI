package com.helo.br.services;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.helo.br.dtos.PedidoDto;
import com.helo.br.entities.Cliente;
import com.helo.br.entities.Pedido;
import com.helo.br.repositories.ClienteRepository;
import com.helo.br.repositories.PedidoRepository;

@Service
public class PedidoService {

	@Autowired
	private PedidoRepository pedidoRepository;

	@Autowired
	private ClienteRepository clienteRepository;

	// buscar todos
	public List<PedidoDto> findAll() {
		return pedidoRepository.findAll().stream().map(p -> new PedidoDto(p.getId(), p.getDescricao(),
				p.getValorTotal(), p.getDataPedido(), p.getCliente().getId())).toList();
	}

	// buscar por id
	public PedidoDto findById(Long id) {
		Pedido pedido = pedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
		return new PedidoDto(pedido.getId(), pedido.getDescricao(), pedido.getValorTotal(), pedido.getDataPedido(),
				pedido.getCliente().getId());
	}

	// inserção pedido
	public PedidoDto insert(PedidoDto dto) {
		Cliente cliente = clienteRepository.findById(dto.getClienteId())
				.orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

		Pedido pedido = new Pedido();
		pedido.setDescricao(dto.getDescricao());
		pedido.setValorTotal(dto.getValorTotal());
		pedido.setDataPedido(LocalDateTime.now());
		pedido.setCliente(cliente);

		pedido = pedidoRepository.save(pedido);

		return new PedidoDto(pedido.getId(), pedido.getDescricao(), pedido.getValorTotal(), pedido.getDataPedido(),
				pedido.getCliente().getId());
	}

	// atualizar
	public PedidoDto update(Long id, PedidoDto dto) {
		Pedido pedido = pedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
		Cliente cliente = clienteRepository.findById(dto.getClienteId())
				.orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

		pedido.setDescricao(dto.getDescricao());
		pedido.setValorTotal(dto.getValorTotal());
		pedido.setCliente(cliente);

		pedido = pedidoRepository.save(pedido);

		return new PedidoDto(pedido.getId(), pedido.getDescricao(), pedido.getValorTotal(), pedido.getDataPedido(),
				pedido.getCliente().getId());
	}

	// deletar
	public void delete(Long id) {
		pedidoRepository.deleteById(id);
	}

	// extra
	public List<PedidoDto> buscarPorNomeCliente(String nome) {
		return pedidoRepository.findByClienteNomeContainingIgnoreCase(nome).stream().map(p -> new PedidoDto(p.getId(),
				p.getDescricao(), p.getValorTotal(), p.getDataPedido(), p.getCliente().getId())).toList();
	}
}