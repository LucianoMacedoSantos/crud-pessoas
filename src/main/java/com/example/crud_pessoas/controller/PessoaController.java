package com.example.crud_pessoas.controller;

import com.example.crud_pessoas.model.Pessoa;
import com.example.crud_pessoas.service.PessoaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController // Define que esta classe é um controlador de API REST
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/pessoas") // Define que a URL base para este controller será http://localhost:4200/pessoas
public class PessoaController {

    @Autowired
    private PessoaService service;

    // C - Create (POST)
    @PostMapping
    public Pessoa criar(@RequestBody Pessoa pessoa) {
        return service.salvar(pessoa);
    }

    // R - Read All (GET)
    @GetMapping
    public List<Pessoa> listarTodas() {
        return service.buscarTodas();
    }

    // R - Read by ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<Pessoa> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(pessoa -> ResponseEntity.ok().body(pessoa))
                .orElse(ResponseEntity.notFound().build());
    }

    // U - Update (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Pessoa> atualizar(@PathVariable Long id, @RequestBody Pessoa pessoaAtualizada) {
        return service.buscarPorId(id)
                .map(pessoaExistente -> {
                    pessoaExistente.setNome(pessoaAtualizada.getNome());
                    pessoaExistente.setEmail(pessoaAtualizada.getEmail());
                    pessoaExistente.setIdade(pessoaAtualizada.getIdade());
                    Pessoa atualizada = service.salvar(pessoaExistente);
                    return ResponseEntity.ok().body(atualizada);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // D - Delete (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(pessoa -> {
                    service.deletar(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/valida-balancete")
    public ResponseEntity<Object> consultarN8N(@RequestBody Map<String, Object> dados) {
        RestTemplate restTemplate = RestTemplate();
        String n8nUrl = "http://localhost:5680/webhook-test/valida-balancete";
        Object resposta = restTemplate.postForObject(n8nUrl, dados, Object.class);
        return ResponseEntity.ok(resposta);
    }
}