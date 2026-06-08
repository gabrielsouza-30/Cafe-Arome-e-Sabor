package com.CafeAromaESabor.CafeAromaESabor.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigo;

    private String nome;

    private String fornecedor;

    private String lote;

    private String validade;

    private Integer quantidade;

    private Double preco;

    private Integer estoqueMinimo;

    @OneToMany(mappedBy = "produto", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<MovimentacaoEstoque> movimentacoes;

    // setter explícito para id (compatibilidade)
    // Obs: Lombok @Data já gera setters, mas adicionamos explicitamente para garantir a geração em todos os ambientes
    public void setId(Long id) { this.id = id; }

}
