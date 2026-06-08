# Guia de Cadastro de Funcionários

## O Problema que Foi Corrigido

Anteriormente, o cadastro de funcionários aceitava formulários incompletos (campos em branco) sem exibir nenhuma mensagem de erro. Agora o sistema **valida todos os campos obrigatórios** antes de salvar.

## Validações Implementadas

Os seguintes campos são obrigatórios e não podem estar em branco:

- **Nome Completo** - Nome do funcionário
- **Cargo** - Cargo ou posição do funcionário
- **Usuário** - Nome de usuário para login (deve ser único se você implementar essa validação)
- **Senha** - Senha para acesso ao sistema

## Como Cadastrar um Funcionário

### Passo 1: Acessar o Sistema
1. Abra seu navegador e acesse: `http://localhost:8082/login`
2. Faça login com:
   - **Usuário:** gerente
   - **Senha:** 1234

### Passo 2: Navegar para Funcionários
1. Após fazer login, você verá o painel principal
2. Clique em "Funcionários" (no menu ou navegação)

### Passo 3: Adicionar Novo Funcionário
1. Clique no botão "Novo Funcionário" ou "Adicionar"
2. Você será redirecionado para `/funcionario/form-inserir`

### Passo 4: Preencher o Formulário
Preencha todos os campos:

```
Nome Completo: João Silva
Cargo: Barista
Usuário: joao_silva
Senha: senha123
```

### Passo 5: Salvar
Clique no botão **"Salvar"**.

## O que Acontece na Validação

### ✅ Se todos os campos estiverem preenchidos:
- O funcionário é salvo no banco de dados
- Você é redirecionado para a listagem de funcionários
- Você verá a mensagem: **"Funcionário cadastrado com sucesso."**

### ❌ Se algum campo estiver vazio:
- O formulário retorna mostrando os campos
- **Mensagens de erro em vermelho** aparecerão abaixo de cada campo vazio
- Exemplos de mensagens:
  - "Nome é obrigatório"
  - "Cargo é obrigatório"
  - "Usuário é obrigatório"
  - "Senha é obrigatória"
- Você pode preencher os campos e tentar novamente

## Exemplo de Teste

### Teste 1: Livrar formulário incompleto
1. Vá para `/funcionario/form-inserir`
2. Deixe todos os campos em branco
3. Clique em "Salvar"
4. **Resultado esperado:** Mensagens de erro em vermelho aparecem nos campos

### Teste 2: Preencher só alguns campos
1. Vá para `/funcionario/form-inserir`
2. Preencha apenas "Nome Completo": "Maria"
3. Deixe os outros em branco
4. Clique em "Salvar"
5. **Resultado esperado:** Apenas os campos vazios mostram mensagens de erro

### Teste 3: Preencher todos os campos
1. Vá para `/funcionario/form-inserir`
2. Preencha:
   - Nome Completo: `Maria da Silva`
   - Cargo: `Atendente`
   - Usuário: `maria_silva`
   - Senha: `senha456`
3. Clique em "Salvar"
4. **Resultado esperado:** Redirecionado para listagem com mensagem de sucesso

## Alterações Técnicas Feitas

### 1. Modelo `Usuario.java`
Adicionadas anotações de validação:
```java
@NotBlank(message = "Nome é obrigatório")
private String nome;

@NotBlank(message = "Cargo é obrigatório")
private String cargo;

@NotBlank(message = "Usuário é obrigatório")
private String usuario;

@NotBlank(message = "Senha é obrigatória")
private String senha;
```

### 2. Controller `FuncionarioController.java`
Atualizados métodos `salvar()` e `atualizar()` para:
- Usar `@Valid` para ativar validação
- Usar `BindingResult` para capturar erros
- Retornar ao formulário se houver erros de validação

```java
@PostMapping("/salvar")
public String salvar(@Valid @ModelAttribute Usuario usuario, 
                     BindingResult result, Model model, 
                     RedirectAttributes redirectAttributes) {
    if (result.hasErrors()) {
        model.addAttribute("usuario", usuario);
        return "funcionario/form-inserir";
    }
    usuarioRepository.save(usuario);
    redirectAttributes.addFlashAttribute("mensagem", "Funcionário cadastrado com sucesso.");
    return "redirect:/funcionario";
}
```

### 3. Templates HTML
Atualizados `form-inserir.html` e `form-alterar.html` para exibir mensagens de erro:
```html
<span th:if="${#fields.hasErrors('nome')}" 
      th:errors="*{nome}" 
      style="color: red; font-size: 0.9em;"></span>
```

## Troubleshooting

### "Mensagem de erro não aparece"
1. Verifique se você encheu o campo com **apenas espaços em branco**
   - Isso não é considerado um campo preenchido
   - Limpe e tente novamente

### "Funcionário não foi salvo"
1. Verifique se todos os campos têm mensagens de erro em vermelho
2. Preencha **todos** os campos obrigatórios
3. Clique em "Salvar" novamente

### "Erro 500 ou erro no servidor"
1. Verifique se a aplicação está rodando
2. Abra o console de logs para ver detalhes do erro
3. Reinicie a aplicação se necessário

## Próximos Passos (Melhorias Futuras)

Quando quiser, você pode adicionar:
- **Validação de unicidade** - Usuário não pode se repetir
- **Validação de comprimento** - Mínimo/máximo de caracteres
- **Hashing de senha** - Armazenar senhas criptografadas (não em texto plano)
- **Confirmação de senha** - Campo de confirmação no cadastro
- **Validação de formato** - Ex: Email, telefone, etc.

---

**Data das alterações:** 2 de Junho de 2026  
**Versão:** 1.0

