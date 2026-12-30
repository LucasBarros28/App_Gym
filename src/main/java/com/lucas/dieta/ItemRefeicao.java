package com.lucas.dieta;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
public class ItemRefeicao {
    
    //id, refeicaoId,alimentoId,gramas
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @NotNull
    private Long refeicaoId;

    @NotNull
    private Long alimentoId;

    @NotNull @Positive @Digits(integer = 4, fraction = 2)
    @Column(name = "gramas")
    private BigDecimal gramas;


    

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRefeicao_Id() {
        return refeicaoId;
    }

    public void setRefeicao_Id(Long refeicaoId) {
        this.refeicaoId = refeicaoId;
    }

    public Long getAlimento_Id() {
        return alimentoId;
    }

    public void setAlimento_Id(Long alimentoId) {
        this.alimentoId = alimentoId;
    }

    public BigDecimal getGramas() {
        return gramas;
    }

    public void setGramas(BigDecimal gramas) {
        this.gramas = gramas;
    }

    


}
