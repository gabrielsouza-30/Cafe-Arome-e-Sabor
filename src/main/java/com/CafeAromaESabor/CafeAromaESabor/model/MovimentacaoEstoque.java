package com.CafeAromaESabor.CafeAromaESabor.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class MovimentacaoEstoque {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;

    private Integer quantidade;

    private String data;

    // carregar produto junto com a movimentação para evitar LazyInitializationException
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "produto_id")
    private Produto produto;

    // carregar usuario junto com a movimentação para evitar LazyInitializationException
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    // adição de setters explícitos para compatibilidade de compilação
    public void setId(Long id) { this.id = id; }
    public void setProduto(Produto produto) { this.produto = produto; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

}
