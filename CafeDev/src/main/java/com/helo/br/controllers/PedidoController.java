package com.helo.br.controllers;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.helo.br.dtos.PedidoDto;
import com.helo.br.services.PedidoService;

@RestController
@RequestMapping("/pedidos")
@CrossOrigin(origins = "*")
public class PedidoController {

	@Autowired
	private PedidoService service;

	@GetMapping
	public List<PedidoDto> findAll() {
		return service.findAll();
	}

	@GetMapping("/{id}")
	public PedidoDto findById(@PathVariable Long id) {
		return service.findById(id);
	}

	@PostMapping
	public PedidoDto insert(@Valid @RequestBody PedidoDto dto) {
		return service.insert(dto);
	}

	@PutMapping("/{id}")
	public PedidoDto update(@PathVariable Long id, @Valid @RequestBody PedidoDto dto) {
		return service.update(id, dto);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		service.delete(id);
	}

	// extra
	@GetMapping("/buscar")
	public List<PedidoDto> buscarPorNomeCliente(@RequestParam String nome) {
		return service.buscarPorNomeCliente(nome);
	}
}