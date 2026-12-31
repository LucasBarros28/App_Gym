package com.lucas.dieta;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ItemRefeicaoRepository extends JpaRepository<ItemRefeicao, Long>{

    List<ItemRefeicao>findByRefeicaoId(Long refeicaoId);
}