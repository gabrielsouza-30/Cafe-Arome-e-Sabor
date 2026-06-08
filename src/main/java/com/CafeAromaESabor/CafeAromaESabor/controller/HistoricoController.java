package com.CafeAromaESabor.CafeAromaESabor.controller;

import com.CafeAromaESabor.CafeAromaESabor.repository.MovimentacaoEstoqueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/historico")
public class HistoricoController {
    @Autowired
    private MovimentacaoEstoqueRepository movimentacaoRepository;

    // READ - Listar todo o histórico de movimentações
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("movimentacoes", movimentacaoRepository.findAll());
        return "historico/listagem";
    }

    // READ - Visualizar detalhes de uma movimentação
    @GetMapping("/{id}")
    public String detalhes(@PathVariable Long id, Model model) {
        movimentacaoRepository.findById(id).ifPresent(movimentacao ->
            model.addAttribute("movimentacao", movimentacao)
        );
        return "historico/detalhes";
    }

    // READ - Filtrar por tipo (entrada/saída)
    @GetMapping("/filtro/tipo/{tipo}")
    public String filtrarPorTipo(@PathVariable String tipo, Model model) {
        model.addAttribute("movimentacoes", movimentacaoRepository.findByTipo(tipo));
        model.addAttribute("tipoSelecionado", tipo);
        return "historico/listagem";
    }
}
