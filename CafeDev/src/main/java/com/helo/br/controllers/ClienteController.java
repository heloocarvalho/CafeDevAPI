package com.helo.br.controllers;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.helo.br.dtos.ClienteDto;
import com.helo.br.services.ClienteService;

@RestController
@RequestMapping("/clientes")
@CrossOrigin(origins = "*")
public class ClienteController {

	@Autowired
	private ClienteService service;

	@GetMapping
	public List<ClienteDto> findAll() {
		return service.findAll();
	}

	@GetMapping("/{id}")
	public ClienteDto findById(@PathVariable Long id) {
		return service.findById(id);
	}

	@PostMapping
	public ClienteDto insert(@Valid @RequestBody ClienteDto dto) {
		return service.insert(dto);
	}

	@PutMapping("/{id}")
	public ClienteDto update(@PathVariable Long id, @Valid @RequestBody ClienteDto dto) {
		return service.update(id, dto);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		service.delete(id);
	}

	@GetMapping("/buscar")
	public List<ClienteDto> buscarPorNome(@RequestParam String nome) {
		return service.findByNome(nome);
	}
}