package dev.java.GeladeiraInteligente.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name="food_item")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class FoodItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // O ID deve vir com as anotações de chave primária

    private String nome;

    @Enumerated(EnumType.STRING) // Importante: salva o nome "FRUTA" no banco em vez de um número (0, 1, 2)
    private CategoriaFood categoria; // Use o nome do Enum que você criou

    private Integer quantidade;
    private LocalDate validade;

    public String getNome() {
        return nome;
    }

    public CategoriaFood getCategoria() {
        return categoria;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setValidade(LocalDate validade) {
        this.validade = validade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public void setCategoria(CategoriaFood categoria) {
        this.categoria = categoria;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
