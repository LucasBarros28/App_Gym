package com.lucas.dieta;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/alimentos")
public class AlimentoController {
    private final AlimentoRepository repo;

    public AlimentoController(AlimentoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Alimento> listar() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Alimento buscar(@PathVariable Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Alimento criar(@Valid @RequestBody Alimento novo) {
        return repo.save(novo);
    }

    @PutMapping("/{id}")
    public Alimento atualizar(@PathVariable Long id, @Valid @RequestBody Alimento dados) {
        Alimento atual = buscar(id);
        atual.setNome(dados.getNome());
        atual.setKcalPor100g(dados.getKcalPor100g());
        return repo.save(atual);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void apagar(@PathVariable Long id) {
        repo.delete(buscar(id));
    }
}