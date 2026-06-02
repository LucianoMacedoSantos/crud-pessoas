package com.example.crud_pessoas.repository;

import com.example.crud_pessoas.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
    // Ao estender o JpaRepository, o Spring já nos dá de bandeja os métodos:
    // save(), findById(), findAll(), deleteById(), etc. Não precisamos programar SQL!
}
