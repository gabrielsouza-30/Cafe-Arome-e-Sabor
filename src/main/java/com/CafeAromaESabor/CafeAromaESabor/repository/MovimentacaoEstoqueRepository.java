package com.CafeAromaESabor.CafeAromaESabor.repository;

import com.CafeAromaESabor.CafeAromaESabor.model.MovimentacaoEstoque;
import com.CafeAromaESabor.CafeAromaESabor.model.Produto;
import com.CafeAromaESabor.CafeAromaESabor.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovimentacaoEstoqueRepository extends JpaRepository<MovimentacaoEstoque, Long> {
    List<MovimentacaoEstoque> findByProduto(Produto produto);
    List<MovimentacaoEstoque> findByUsuario(Usuario usuario);
    List<MovimentacaoEstoque> findByTipo(String tipo);
}
