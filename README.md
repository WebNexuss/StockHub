# StockHub 🏗️📱

Sistema de controle de estoque mobile-first voltado para canteiros de obra, com foco em simplicidade operacional, cadastro de materiais/obras, registro de entradas e saídas, histórico de movimentações e segurança.

---

## 🛠️ Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.2.x**
  - Spring Web (APIs REST)
  - Spring Data JPA (Persistência e ORM)
  - Spring Validation (Bean Validation)
- **Banco de Dados**:
  - PostgreSQL (Produção / Desenvolvimento)
  - H2 Database (Testes automatizados)
- **Documentação da API**:
  - SpringDoc OpenAPI (Swagger UI)
- **Gerenciamento de Dependências**:
  - Apache Maven

---

## 📂 Arquitetura do Projeto

O projeto segue o padrão arquitetural em camadas (`Controller`, `Service`, `Repository`, `Model` e `DTO`), garantindo o desacoplamento e a segurança ao nunca expor entidades JPA diretamente nas requisições/respostas HTTP.

```text
src/main/java/com/stockhub/
├── controller/        # Endpoints REST (Materiais, Obras, Depósitos, Entradas)
├── dto/               # Data Transfer Objects com validações
├── model/             # Entidades JPA (Material, Obra, Deposito, Movimentacao)
├── repository/        # Interfaces Spring Data JPA
└── service/           # Regras de negócio transacionais
```

---

## 🚀 Endpoints da API

### 1. Materiais (`/api/materiais`)
- `POST /api/materiais` - Cadastrar novo material
- `GET /api/materiais` - Listar todos os materiais
- `GET /api/materiais/{id}` - Buscar material por ID
- `PUT /api/materiais/{id}` - Atualizar material
- `DELETE /api/materiais/{id}` - Excluir material

### 2. Obras (`/api/obras`)
- `POST /api/obras` - Cadastrar nova obra
- `GET /api/obras` - Listar todas as obras
- `GET /api/obras/{id}` - Buscar obra por ID
- `PUT /api/obras/{id}` - Atualizar obra
- `DELETE /api/obras/{id}` - Excluir obra

### 3. Depósitos (`/api/depositos`)
- `POST /api/depositos` - Cadastrar novo depósito vinculado a uma obra
- `GET /api/depositos` - Listar todos os depósitos
- `GET /api/depositos/{id}` - Buscar depósito por ID
- `PUT /api/depositos/{id}` - Atualizar depósito
- `DELETE /api/depositos/{id}` - Excluir depósito

### 4. Entradas de Materiais (`/api/movimentacoes/entradas`)
- `POST /api/movimentacoes/entradas` - Registrar entrada de materiais no estoque
- `GET /api/movimentacoes/entradas` - Listar todas as entradas registradas
- `GET /api/movimentacoes/entradas/{id}` - Buscar entrada por ID

---

## 🧪 Como Executar o Projeto

### Pré-requisitos
- Java 17 instalado
- Maven instalado
- Banco de dados PostgreSQL configurado

### Passos para Executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/WebNexuss/StockHub.git
   cd StockHub
   ```

2. Configure o arquivo `src/main/resources/application.properties` com suas credenciais do PostgreSQL.

3. Compile e execute o projeto via Maven:
   ```bash
   mvn spring-boot:run
   ```

4. Acesse a documentação interativa do **Swagger UI**:
   👉 `http://localhost:8080/swagger-ui.html`

---

## 📜 Licença
Projeto desenvolvido para fins operacionais e de gestão de canteiros de obra.
