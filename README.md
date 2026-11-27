# Sistema de Produtos e Categorias - Full Stack

Este é o projeto final da disciplina de Frameworks Web II. Trata-se de uma aplicação Full Stack completa para o gerenciamento de um catálogo de produtos e suas respectivas categorias, com autenticação de usuários via JWT e documentação de API com Swagger.

##  Tecnologias Utilizadas

### Backend
* **Java 25**
* **Spring Boot 4.0.0** (Web, Data JPA, Security, Validation)
* **Banco de Dados:** H2 (em memória)
* **Autenticação:** JWT (JSON Web Tokens) com Auth0
* **Documentação:** Swagger / OpenAPI 3 (SpringDoc)

### Frontend
* **React.js** (com Vite)
* **React Router DOM** (Roteamento)
* **Axios** (Consumo de API)
* **Material-UI (MUI)** (Estilização e Componentes)
* **JavaScript**

---

##  Integrante

* **Natasha Pedroso Dias Alves, Vinicius de Morais Furriel** - *Desenvolvimento Full Stack*

---

##  Como executar o projeto localmente

O projeto é dividido em duas pastas: o backend (`produto-categoria-api`) e o frontend (`frontend`). Você precisará de dois terminais abertos.

### 1. Clonar o repositório
```bash
git clone https://github.com/natashapedroso/TrabalhoFullSteckJoao.git

## Terminal pro BackEnd
cd produto-categoria-api
.\mvnw.cmd spring-boot:run

## Terminal pro FrontEnd
cd frontend
npm install
npm run dev

##   Acessar no navegador
Com os dois servidores rodando, abra o seu navegador e acesse as seguintes URLs:

Frontend (Aplicação Web): http://localhost:5173

Documentação da API (Swagger): http://localhost:8081/swagger-ui.html

Console do Banco de Dados (H2): http://localhost:8081/h2-console

## Autenticaçao e acesso
A API está protegida com JWT. Para testar as rotas de CRUD:

Pelo Frontend: Crie uma conta na tela de registro e faça login normalmente.

Pelo Swagger/Postman:

Faça um POST para /api/auth/register com {"login": "admin", "senha": "123"}.

Faça um POST para /api/auth/login com as mesmas credenciais.

Copie o token retornado e envie no cabeçalho Authorization: Bearer <token> (ou use o botão "Authorize" no Swagger).