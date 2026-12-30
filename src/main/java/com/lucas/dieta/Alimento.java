package com.lucas.dieta;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
public class Alimento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 100)
    private String nome;

    @NotNull @PositiveOrZero @Digits(integer = 4, fraction = 2)
    @Column(name = "kcal_por_100g")
    private BigDecimal kcalPor100g;

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public BigDecimal getKcalPor100g() { return kcalPor100g; }
    public void setKcalPor100g(BigDecimal kcal) { this.kcalPor100g = kcal; }
}