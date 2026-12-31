package com.lucas.dieta;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


@RestController
@RequestMapping("/itens")
public class ItemRefeicaoController {
    private final ItemRefeicaoRepository repo;

    public ItemRefeicaoController(ItemRefeicaoRepository repo){
        this.repo=repo;
    }
    @GetMapping
    public List<ItemRefeicao>listar(){
        return repo.findAll();
    }

     @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ItemRefeicao criar(@Valid @RequestBody ItemRefeicao novo) {
        return repo.save(novo);
    }

    @GetMapping("/{id}")
    public ItemRefeicao buscar(@PathVariable Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
