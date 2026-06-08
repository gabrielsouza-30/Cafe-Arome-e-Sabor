# CafeAromaESabor

Web application para gerenciar produtos, funcionários, estoque e histórico de movimentações de uma cafeteria.

## Funcionalidades

- Autenticação e autorização
  - Página de login em `/login` (configuração em `config/SecurityConfig.java`).
  - Usuários de teste (conforme `SecurityConfig`):
    - gerente / 1234 (role: ADMIN)
    - atendente / 12345 (role: USER)
- Gestão de produtos
  - Listagem de produtos (`templates/produto/listagem.html`).
  - Inserção e alteração de produtos (`templates/produto/form-inserir.html`, `form-alterar.html`).
- Gestão de funcionários
  - Listagem, inserção e alteração (`templates/funcionario/*`).
- Estoque (movimentações)
  - Inserir/alterar movimentações de estoque e visualizar (`templates/estoque/movimentacao.html`, `form-inserir.html`, `form-alterar.html`).
- Histórico
  - Visualizar histórico de movimentações (`templates/historico/listagem.html`).
- H2 Console (ambiente dev)
  - Console H2 disponível em `/h2-console` se habilitado nas propriedades.
- Recursos estáticos
  - CSS em `static/css/style.css` e outros recursos em `static/`.

## Estrutura relevante do projeto

- `src/main/java/com/CafeAromaESabor/CafeAromaESabor/config` — configuração de segurança e aplicação.
- `src/main/java/.../controller` — controladores MVC.
- `src/main/resources/templates` — templates Thymeleaf.
- `src/main/resources/static` — arquivos estáticos (CSS, JS, imagens).

## Requisitos

- Java 17+ (verifique `pom.xml`).
- Git instalado e configurado.
- Maven Wrapper incluído no projeto (`mvnw`, `mvnw.cmd`).

## Build e execução (Windows PowerShell)

Rodando em modo desenvolvimento com o wrapper Maven:

```
cd "C:\Users\TIDEV41\Downloads\CafeAromaESabor\CafeAromaESabor"
.\mvnw.cmd spring-boot:run
```

Gerar jar e executar:

```
.\mvnw.cmd clean package
java -jar target\CafeAromaESabor-0.0.1-SNAPSHOT.jar
```

Alterar porta (exemplo para 8081):

```
java -jar -Dserver.port=8081 target\CafeAromaESabor-0.0.1-SNAPSHOT.jar
```

## Como colocar este projeto no GitHub usando IntelliJ IDEA (resumo)

1. Criar um repositório no GitHub (não inicializar com README/.gitignore).
2. Abrir o projeto no IntelliJ: File → Open... → selecione a pasta do projeto.
3. Habilitar Git: VCS → Enable Version Control Integration... → Git.
4. Criar `.gitignore` (ex.: `target/`, `.idea/`, `*.iml`).
5. Commitar: VCS → Commit... (Ctrl+K) → Commit and Push...
6. Se necessário, adicionar remoto: VCS → Git → Remotes... → + → insira URL `https://github.com/USERNAME/REPO.git`.
7. Autenticar via token (File → Settings → Version Control → GitHub) ou usar PAT quando solicitado ao push.

## .gitignore recomendado (exemplo)

Adicione no arquivo `.gitignore` do repositório estas entradas principais:

```
# IntelliJ
.idea/
*.iml

# Build
target/
*.class
*.jar

# OS
.DS_Store

# Logs
*.log

# Maven wrapper jar (se você preferir não comitar)
.mvn/wrapper/maven-wrapper.jar
```

## Notas e Troubleshooting

- Porta em uso: se o Tomcat não iniciar por conflito de porta, verifique `server.port` em `src/main/resources/application.properties` ou use a opção `-Dserver.port` ao executar o jar. Use `netstat -ano | findstr :PORT` no PowerShell para localizar PID e `taskkill /PID <PID> /F` para matar o processo.
- Erro NoClassDefFoundError: `ch.qos.logback.classic.spi.ThrowableProxy` — se ocorrer, adicione dependência `logback-classic` no `pom.xml`.
- CSRF e logout: o projeto atualmente tem CSRF desabilitado em `SecurityConfig`. Para produção, habilite CSRF e use um formulário POST para `/logout` com token `_csrf`.

---

Se desejar, eu posso:
- 1) Gerar e adicionar automaticamente `.gitignore` neste repositório local agora.
- 2) Gerar um arquivo `README.md` mais detalhado (com badges, instruções de contribution, templates de PR).
- 3) Fornecer um script PowerShell que inicializa o repo local, cria commit inicial e faz o push (só preciso do URL do repositório remoto).

Diga qual dessas ações você quer que eu faça em seguida.
# Cafe-Arome-e-Sabor
