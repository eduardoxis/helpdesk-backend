package com.dudu.helpdesk;



import java.util.ArrayList;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.dudu.helpdesk.domain.Chamado;
import com.dudu.helpdesk.domain.Cliente;
import com.dudu.helpdesk.domain.Tecnico;
import com.dudu.helpdesk.domain.enums.Perfil;
import com.dudu.helpdesk.domain.enums.Prioridade;
import com.dudu.helpdesk.domain.enums.Status;
import com.dudu.helpdesk.repositories.ChamadoRepository;
import com.dudu.helpdesk.repositories.ClienteRepository;
import com.dudu.helpdesk.repositories.TecnicoRepository;

@SpringBootApplication
public class HelpdeskApplication implements CommandLineRunner{
	
	@Autowired
	private TecnicoRepository tecnicoRepository;
	@Autowired
	private ClienteRepository clienteRepository;
	@Autowired
	private ChamadoRepository chamadoRepository;

	public static void main(String[] args) {
		SpringApplication.run(HelpdeskApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		Tecnico tec1 = new Tecnico(null, "Carlos Eduardo", "71423666789", "carloseduardoveras45@gmail.com", "123");
		tec1.addPerfil(Perfil.ADMIN);
		
		Cliente cli1 = new Cliente(null, "Rodrigo Antonio", "71423666787", "rodrigoantonio@gmail.com", "123");
		cli1.addPerfil(Perfil.CLIENTE);
		
		Chamado c1 = new Chamado(null, Prioridade.MEDIA, Status.ANDAMENTO, "Chamado 01", "Primeiro Chamado", tec1, cli1);
		
		tecnicoRepository.saveAll(Arrays.asList(tec1));
		clienteRepository.saveAll(Arrays.asList(cli1));
		chamadoRepository.saveAll(Arrays.asList(c1));
				
	}

}
