package com.lucas.dieta;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/itens")
public class ItemRefeicaoController {
    private final ItemRefeicaoRepository itemRepo;
    private final RefeicaoRepository refeicaoRepo;
    private final AlimentoRepository alimentoRepo;

    public ItemRefeicaoController(ItemRefeicaoRepository itemRepo,
            RefeicaoRepository refeicaoRepo,
            AlimentoRepository alimentoRepo) {
        this.itemRepo = itemRepo;
        this.refeicaoRepo = refeicaoRepo;
        this.alimentoRepo = alimentoRepo;
    }

    @GetMapping
    public List<ItemRefeicao> listar() {
        return itemRepo.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ItemRefeicao criar(@Valid @RequestBody ItemRefeicao novo) {
        if (!refeicaoRepo.existsById(novo.getRefeicaoId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Refeição não encontrada");
        }
                if (!alimentoRepo.existsById(novo.getAlimentoId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Alimento não encontrado");
        }
        return itemRepo.save(novo);
    }

    @GetMapping("/{id}")
    public ItemRefeicao buscar(@PathVariable Long id) {
        return itemRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
