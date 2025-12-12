package com.dudu.helpdesk.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dudu.helpdesk.domain.Tecnico;
import com.dudu.helpdesk.repositories.TecnicoRepository;

@Service
public class TecnicoService {

	@Autowired
	private TecnicoRepository repository;
	
	public Tecnico FindById(Integer Id) {
		Optional<Tecnico> obj = repository.findById(Id);
		return obj.orElse(null);  
	}
}
