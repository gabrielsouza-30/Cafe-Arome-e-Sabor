package com.CafeAromaESabor.CafeAromaESabor.controller;

import com.CafeAromaESabor.CafeAromaESabor.model.Produto;
import com.CafeAromaESabor.CafeAromaESabor.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/produto")
public class ProdutoController {
    @Autowired
    private ProdutoRepository produtoRepository;

    // READ - Listar todos os produtos
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("produtos", produtoRepository.findAll());
        return "produto/listagem";
    }

    // READ - Buscar produto por ID
    @GetMapping("/{id}")
    public String buscarPorId(@PathVariable Long id, Model model) {
        produtoRepository.findById(id).ifPresent(produto ->
            model.addAttribute("produto", produto)
        );
        return "produto/detalhes";
    }

    // CREATE - Formulário de inserção
    @GetMapping("/form-inserir")
    public String formInserir(Model model) {
        model.addAttribute("produto", new Produto());
        return "produto/form-inserir";
    }

    // CREATE - Salvar novo produto
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Produto produto, RedirectAttributes redirectAttributes) {
        produtoRepository.save(produto);
        redirectAttributes.addFlashAttribute("mensagem", "Produto cadastrado com sucesso.");
        return "redirect:/produto";
    }

    // UPDATE - Formulário de alteração
    @GetMapping("/{id}/form-alterar")
    public String formAlterar(@PathVariable Long id, Model model) {
        produtoRepository.findById(id).ifPresent(produto ->
            model.addAttribute("produto", produto)
        );
        return "produto/form-alterar";
    }

    // UPDATE - Atualizar produto
    @PostMapping("/{id}/atualizar")
    public String atualizar(@PathVariable Long id, @ModelAttribute Produto produto, RedirectAttributes redirectAttributes) {
        produto.setId(id);
        produtoRepository.save(produto);
        redirectAttributes.addFlashAttribute("mensagem", "Produto atualizado com sucesso.");
        return "redirect:/produto";
    }

    // DELETE - Deletar produto
    @GetMapping("/{id}/deletar")
    public String deletar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        produtoRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("mensagem", "Produto removido com sucesso.");
        return "redirect:/produto";
    }
}
