package com.dudu.helpdesk.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dudu.helpdesk.domain.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Integer> {

}
