package com.example.crud_pessoas.service;

import com.example.crud_pessoas.model.Pessoa;
import com.example.crud_pessoas.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Diz ao Spring que esta é uma classe de serviço (regras de negócio)
public class PessoaService {

    @Autowired // Injeta automaticamente a interface repository que criamos no passo anterior
    private PessoaRepository repository;

    public Pessoa salvar(Pessoa pessoa) {
        return repository.save(pessoa);
    }

    public List<Pessoa> buscarTodas() {
        return repository.findAll();
    }

    public Optional<Pessoa> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
