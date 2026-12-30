package com.lucas.dieta;

import java.time.LocalDate;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Refeicao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull 
    @Column(name="usuarioId")
    private Long usuarioId;

    
    @NotNull
    private LocalDate data;

    @NotBlank @Size(max=100)
    private String nome;

    
    public Long getId() { return id; }
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
}
