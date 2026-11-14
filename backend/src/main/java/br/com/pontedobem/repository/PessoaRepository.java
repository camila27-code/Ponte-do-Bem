package br.com.pontedobem.repository;

import br.com.pontedobem.entity.Pessoa;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<Pessoa, Long>{

}
