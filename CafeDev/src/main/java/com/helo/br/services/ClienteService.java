package com.helo.br.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.helo.br.dtos.ClienteDto;
import com.helo.br.entities.Cliente;
import com.helo.br.repositories.ClienteRepository;

@Service
public class ClienteService {

	@Autowired
	private ClienteRepository repository;

	public List<ClienteDto> findAll() {
		return repository.findAll().stream().map(ClienteDto::new).toList();
	}

	public ClienteDto findById(Long id) {
		Cliente cliente = repository.findById(id).orElseThrow();
		return new ClienteDto(cliente);
	}

	public ClienteDto insert(ClienteDto dto) {
		Cliente entity = new Cliente();
		entity.setNome(dto.getNome());
		entity.setEmail(dto.getEmail());
		entity = repository.save(entity);
		return new ClienteDto(entity);
	}

	public ClienteDto update(Long id, ClienteDto dto) {
		Cliente entity = repository.findById(id).orElseThrow();
		entity.setNome(dto.getNome());
		entity.setEmail(dto.getEmail());
		entity = repository.save(entity);
		return new ClienteDto(entity);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}

	public List<ClienteDto> findByNome(String nome) {
		return repository.findByNomeContainingIgnoreCase(nome).stream().map(ClienteDto::new).toList();
	}
}