<h1 align="center">💬 ForumHub - Projeto Spring Boot</h1>

<p align="center">
  Aplicação web desenvolvida com Java e Spring Boot que simula um fórum de discussão online, promovendo o aprendizado colaborativo entre usuários.
</p>

<p align="center">
  <img src="https://github.com/user-attachments/assets/9360ad45-4d9b-4a79-92bc-96d61a98db1c" alt="FórumHub">
</p>

---

## 🎯 Objetivo

O **ForumHub** é parte do Challenge ONE e tem como foco praticar o desenvolvimento com o ecossistema Spring, aplicando boas práticas em um ambiente realista de fórum online.

Funcionalidades principais:

- 🔐 Autenticação e autorização de usuários (JWT)
- 💬 Criação e gerenciamento de tópicos de discussão
- 💡 Respostas aos tópicos e interações entre usuários
- 🎓 Organização por cursos e categorias
- ✅ Validações robustas de dados e segurança nas rotas

---

## 🛠️ Tecnologias e Ferramentas

- Java 17+
- Maven
- Spring Boot
- Spring Security
- Spring Data JPA
- Flyway (migrations)
- Lombok
- PostgreSQL (ou outro banco relacional)
- Java JWT
- Swagger (SpringDoc)

---

## 🚀 Como executar o projeto

1. **Clone o repositório:**
   ```bash
   git clone git@github.com:marcio-lsantos/forumhub.git
   cd forumhub
   ```

2. **Configure o banco de dados:**
   - Altere as configurações em `src/main/resources/application.properties` com suas credenciais de acesso.
   - O Flyway executará automaticamente as migrations ao iniciar a aplicação.

3. **Compile o projeto:**
   - Linux/macOS:
     ```bash
     ./mvnw clean install
     ```
   - Windows:
     ```cmd
     mvnw.cmd clean install
     ```

4. **Execute a aplicação:**
   - Linux/macOS:
     ```bash
     ./mvnw spring-boot:run
     ```
   - Windows:
     ```cmd
     mvnw.cmd spring-boot:run
     ```

5. **Acesse no navegador:**
   ```
   http://localhost:8080
   ```

---

## 📁 Estrutura de Diretórios

```
├── src/
│   ├── main/
│   │   ├── java/challenge/forumhub/   → Código-fonte
│   │   └── resources/                 → Configurações e assets
│   └── test/                         → Testes automatizados
├── db/migration/                     → Scripts de migrations (Flyway)
├── pom.xml                           → Gerenciador de dependências (Maven)
```

---

## 🔐 Autenticação

A aplicação utiliza **JWT** para proteger rotas e recursos sensíveis.  
Para testar endpoints protegidos:

1. Faça login e obtenha um token JWT.
2. Use o token no cabeçalho `Authorization` no formato:

   ```
   Authorization: Bearer <seu-token>
   ```

---

## 📚 Documentação da API

Acesse a documentação interativa gerada pelo Swagger:

```
http://localhost:8080/swagger-ui/index.html
```

---

## 📄 Licença

Este projeto está licenciado sob a **Licença MIT**.  
Consulte o arquivo [`LICENSE.txt`](./LICENSE.txt) para mais informações.

---
