# 🎮 Press Start: Voluntariado

Sistema web em **Java** que conecta **ONGs** e **voluntários**. Cada perfil acessa só o seu módulo: o administrador gerencia todo o sistema, e a ONG publica e gerencia as próprias vagas de voluntariado. A interface tem visual retrô inspirado em jogos de plataforma.

Projeto final individual da disciplina **Desenvolvimento de Software para Web 1 (DSW1)**, do curso de **ADS no IFSP Campus Araraquara**.

---

## ✨ Funcionalidades

- **Login e logout** com sessão HTTP.
- **4 CRUDs completos** (listagem em tabela e formulário em JSP):
  - Tipos de usuário, com permissões por módulo (administrativo, ONG e voluntário)
  - Usuários
  - ONGs
  - Vagas de voluntariado
- **Controle de acesso por perfil**, com menu dinâmico conforme as permissões do usuário logado.
- **Validação de formulários com regex** (CNPJ, telefone, UF e campos numéricos).
- **Tratamento de erros**, com página 404 personalizada e registro de exceções.

## 🔐 Segurança aplicada

| Prática | Como foi implementada |
|---|---|
| Senhas com hash | **SHA-512** (`MessageDigest`): a senha nunca é salva em texto puro |
| Proteção contra fixação de sessão | Ao fazer login, a sessão anterior é invalidada e uma nova é criada |
| Expiração de sessão | Sessão encerrada após 10 minutos de inatividade |
| Cookies protegidos | Cookie de sessão com `HttpOnly`, configurado no `web.xml` |
| Autorização por módulo | **Filtros** (`FiltroApp`, `FiltroAdm`, `FiltroOng`) bloqueiam o acesso a rotas sem a permissão correspondente |

## 🏗️ Arquitetura

Padrão **MVC** com um **Front Controller**: um único Servlet recebe as requisições e despacha cada uma pelo parâmetro `task`.

```
Requisição ──▶ Filtros (autenticação/permissão) ──▶ FrontController ──▶ DAO ──▶ MySQL
                                                          │
                                                          └──▶ JSP (view)
```

```
src/java/
├── controller/   # FrontController, filtros de acesso, ServletContextListener
├── model/        # Entidades + DAOs (TipoUsuario, Usuario, Ong, Vaga)
└── framework/
    ├── dao/      # DAO genérico + pool de conexões (Singleton)
    ├── config/   # Configuração externa em XML
    ├── log/      # Registro de exceções
    └── util/     # Hash (SHA-512)
web/home/
├── login.jsp
└── app/
    ├── adm/      # telas do módulo administrativo
    └── ong/      # telas do módulo ONG
bd/               # script SQL + modelo do MySQL Workbench (.mwb)
```

- Um **`ServletContextListener`** inicia e encerra os recursos da aplicação, como o pool de conexões, junto com o servidor.

## 🗄️ Banco de dados

MySQL com 4 tabelas relacionadas: `tipo_usuario`, `ong`, `usuario` (com vínculo opcional a uma ONG) e `vaga` (vinculada a uma ONG). O script completo está em [`bd/pressstart.sql`](bd/pressstart.sql), e o modelo ER em `bd/pressstart.mwb`.

## 🛠️ Tecnologias

- Java (Jakarta EE): Servlets, Filters, Listeners e JSP
- JDBC + MySQL
- Apache Tomcat 10
- HTML, CSS (fonte *Press Start 2P*) e validação com regex
- NetBeans (Ant) e Git

## ▶️ Como executar

1. Rode o script `bd/pressstart.sql` no MySQL.
2. Ajuste usuário e senha do banco em `src/java/framework/config/app-config.xml`.
3. Abra o projeto no **NetBeans** com o **Tomcat 10** configurado e execute.
4. Acesse `http://localhost:8080/PressStart`.

## 👩‍💻 Desenvolvido por

**Lauane Alves Santana** · [GitHub](https://github.com/lauanesantana) · [LinkedIn](https://www.linkedin.com/in/lauanesantana)
