package com.CafeAromaESabor.CafeAromaESabor.controller;

import com.CafeAromaESabor.CafeAromaESabor.model.Usuario;
import com.CafeAromaESabor.CafeAromaESabor.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/funcionario")
public class FuncionarioController {
    @Autowired
    private UsuarioRepository usuarioRepository;

    // READ - Listar todos os funcionários (usuários)
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioRepository.findAll());
        // A mensagem flash será automaticamente adicionada ao Model pelo Spring
        // Spring adiciona automaticamente flash attributes ao Model após redirect
        return "funcionario/listagem";
    }

    // READ - Buscar funcionário por ID
    @GetMapping("/{id}")
    public String buscarPorId(@PathVariable Long id, Model model) {
        usuarioRepository.findById(id).ifPresent(usuario ->
            model.addAttribute("usuario", usuario)
        );
        return "funcionario/detalhes";
    }

    // CREATE - Formulário de inserção
    @GetMapping("/form-inserir")
    public String formInserir(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "funcionario/form-inserir";
    }

    // CREATE - Salvar novo funcionário
    @PostMapping("/salvar")
    public String salvar(@Valid Usuario usuario, BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("usuario", usuario);
            return "funcionario/form-inserir";
        }
        usuarioRepository.save(usuario);
        redirectAttributes.addFlashAttribute("mensagem", "Funcionário cadastrado com sucesso.");
        return "redirect:/funcionario";
    }

    // UPDATE - Formulário de alteração
    @GetMapping("/{id}/form-alterar")
    public String formAlterar(@PathVariable Long id, Model model) {
        usuarioRepository.findById(id).ifPresent(usuario ->
            model.addAttribute("usuario", usuario)
        );
        return "funcionario/form-alterar";
    }

    // UPDATE - Atualizar funcionário
    @PostMapping("/{id}/atualizar")
    public String atualizar(@PathVariable Long id, @Valid @ModelAttribute Usuario usuario, BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("usuario", usuario);
            return "funcionario/form-alterar";
        }
        usuario.setId(id);
        usuarioRepository.save(usuario);
        redirectAttributes.addFlashAttribute("mensagem", "Funcionário atualizado com sucesso.");
        return "redirect:/funcionario";
    }

    // DELETE - Deletar funcionário
    @GetMapping("/{id}/deletar")
    public String deletar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        usuarioRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("mensagem", "Funcionário removido com sucesso.");
        return "redirect:/funcionario";
    }
}
