package com.helo.br.dtos;

import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PedidoDto {

	private Long id;

	@NotBlank(message = "A descrição é obrigatória")
	private String descricao;

	@NotNull(message = "O valor não pode ser nulo")
	@Positive(message = "O valor total deve ser maior que zero")
	private Double valorTotal;

	private LocalDateTime dataPedido;

	@NotNull(message = "O ID do cliente é obrigatório")
	private Long clienteId;

	public PedidoDto() {
	}

	public PedidoDto(Long id, String descricao, Double valorTotal, LocalDateTime dataPedido, Long clienteId) {
		this.id = id;
		this.descricao = descricao;
		this.valorTotal = valorTotal;
		this.dataPedido = dataPedido;
		this.clienteId = clienteId;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Double getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(Double valorTotal) {
		this.valorTotal = valorTotal;
	}

	public LocalDateTime getDataPedido() {
		return dataPedido;
	}

	public void setDataPedido(LocalDateTime dataPedido) {
		this.dataPedido = dataPedido;
	}

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}
}