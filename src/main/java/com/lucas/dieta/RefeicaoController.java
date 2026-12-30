package com.lucas.dieta;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


@RestController
@RequestMapping("/refeicoes")

public class RefeicaoController {
    private final RefeicaoRepository repo;

    public RefeicaoController(RefeicaoRepository repo){
        this.repo=repo;
    }
    @GetMapping
    public List<Refeicao>listar(){
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Refeicao buscar(@PathVariable Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Refeicao criar(@Valid @RequestBody Refeicao novo) {
        return repo.save(novo);
    }

    @PutMapping("/{id}")
    public Refeicao atualizar(@PathVariable Long id, @Valid @RequestBody Refeicao dados) {
        Refeicao atual = buscar(id);
        atual.setNome(dados.getNome());
        atual.setData(dados.getData());
        return repo.save(atual);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void apagar(@PathVariable Long id) {
        repo.delete(buscar(id));
    }
    
    
}
