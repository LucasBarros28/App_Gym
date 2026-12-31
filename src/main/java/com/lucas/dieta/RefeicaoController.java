package com.lucas.dieta;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.math.RoundingMode;

@RestController
@RequestMapping("/refeicoes")

public class RefeicaoController {
    private final RefeicaoRepository refepo;
    private final ItemRefeicaoRepository itemRepo;
    private final AlimentoRepository alimRepo;

    public RefeicaoController(RefeicaoRepository refepo, ItemRefeicaoRepository itemRepo, AlimentoRepository aliRepo) {
        this.refepo = refepo;
        this.itemRepo = itemRepo;
        this.alimRepo = aliRepo;
    }

    @GetMapping
    public List<Refeicao> listar() {
        return refepo.findAll();
    }

    @GetMapping("/{id}")
    public Refeicao buscar(@PathVariable Long id) {
        return refepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Refeicao criar(@Valid @RequestBody Refeicao novo) {
        return refepo.save(novo);
    }

    @PutMapping("/{id}")
    public Refeicao atualizar(@PathVariable Long id, @Valid @RequestBody Refeicao dados) {
        Refeicao atual = buscar(id);
        atual.setNome(dados.getNome());
        atual.setData(dados.getData());
        return refepo.save(atual);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void apagar(@PathVariable Long id) {
        refepo.delete(buscar(id));
    }

    @GetMapping("/{id}/total")
    public BigDecimal total(@PathVariable Long id) {
        buscar(id);

        BigDecimal total = BigDecimal.ZERO;

        for (ItemRefeicao item : itemRepo.findByRefeicaoId(id)) {
            Alimento alimento = alimRepo.findById(item.getAlimentoId()).orElseThrow();
            BigDecimal kcal = alimento.getKcalPor100g()
                    .multiply(item.getGramas())
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            total =total.add(kcal);
        }

        return total;
    }
}
