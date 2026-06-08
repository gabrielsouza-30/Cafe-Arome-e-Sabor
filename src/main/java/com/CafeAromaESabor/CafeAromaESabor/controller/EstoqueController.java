package com.CafeAromaESabor.CafeAromaESabor.controller;

import com.CafeAromaESabor.CafeAromaESabor.model.MovimentacaoEstoque;
import com.CafeAromaESabor.CafeAromaESabor.repository.MovimentacaoEstoqueRepository;
import com.CafeAromaESabor.CafeAromaESabor.repository.ProdutoRepository;
import com.CafeAromaESabor.CafeAromaESabor.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/estoque")
public class EstoqueController {
    @Autowired
    private MovimentacaoEstoqueRepository movimentacaoRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // READ - Listar todas as movimentações de estoque
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("movimentacoes", movimentacaoRepository.findAll());
        return "estoque/movimentacao";
    }

    // READ - Buscar movimentação por ID
    @GetMapping("/{id}")
    public String buscarPorId(@PathVariable Long id, Model model) {
        movimentacaoRepository.findById(id).ifPresent(movimentacao ->
            model.addAttribute("movimentacao", movimentacao)
        );
        return "estoque/detalhes";
    }

    // CREATE - Formulário de inserção
    @GetMapping("/form-inserir")
    public String formInserir(Model model) {
        model.addAttribute("movimentacaoEstoque", new MovimentacaoEstoque());
        model.addAttribute("produtos", produtoRepository.findAll());
        model.addAttribute("usuarios", usuarioRepository.findAll());
        return "estoque/form-inserir";
    }

    // CREATE - Salvar nova movimentação
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute MovimentacaoEstoque movimentacaoEstoque,
                         @RequestParam(required = false) Long produtoId,
                         @RequestParam(required = false) Long usuarioId,
                         RedirectAttributes redirectAttributes) {
        if (produtoId != null) {
            produtoRepository.findById(produtoId).ifPresent(p -> movimentacaoEstoque.setProduto(p));
        }
        if (usuarioId != null) {
            usuarioRepository.findById(usuarioId).ifPresent(u -> movimentacaoEstoque.setUsuario(u));
        }
        movimentacaoRepository.save(movimentacaoEstoque);
        redirectAttributes.addFlashAttribute("mensagem", "Movimentação cadastrada com sucesso.");
        return "redirect:/estoque";
    }

    // UPDATE - Formulário de alteração
    @GetMapping("/{id}/form-alterar")
    public String formAlterar(@PathVariable Long id, Model model) {
        var opt = movimentacaoRepository.findById(id);
        if (opt.isEmpty()) {
            // se não existir a movimentação, redireciona para a listagem
            return "redirect:/estoque";
        }
        model.addAttribute("movimentacaoEstoque", opt.get());
        model.addAttribute("produtos", produtoRepository.findAll());
        model.addAttribute("usuarios", usuarioRepository.findAll());
        return "estoque/form-alterar";
    }

    // UPDATE - Atualizar movimentação
    @PostMapping("/{id}/atualizar")
    public String atualizar(@PathVariable Long id,
                           @ModelAttribute MovimentacaoEstoque movimentacaoEstoque,
                           @RequestParam(required = false) Long produtoId,
                           @RequestParam(required = false) Long usuarioId,
                           RedirectAttributes redirectAttributes) {
        movimentacaoEstoque.setId(id);
        if (produtoId != null) {
            produtoRepository.findById(produtoId).ifPresent(p -> movimentacaoEstoque.setProduto(p));
        }
        if (usuarioId != null) {
            usuarioRepository.findById(usuarioId).ifPresent(u -> movimentacaoEstoque.setUsuario(u));
        }
        movimentacaoRepository.save(movimentacaoEstoque);
        redirectAttributes.addFlashAttribute("mensagem", "Movimentação atualizada com sucesso.");
        return "redirect:/estoque";
    }

    // DELETE - Deletar movimentação
    @GetMapping("/{id}/deletar")
    public String deletar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        movimentacaoRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("mensagem", "Movimentação removida com sucesso.");
        return "redirect:/estoque";
    }
}
