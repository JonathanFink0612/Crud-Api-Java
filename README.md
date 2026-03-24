# 🧑‍💼 Pessoa API

API REST para cadastro de **Pessoas** e seus **Endereços**, desenvolvida como teste prático para vaga de Estagiário Back-end Java.

---

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Versão | Finalidade |
|---|---|---|
| Java | 21 | Linguagem principal |
| Spring Boot | 3.3.0 | Framework principal |
| Spring Data JPA | 3.3.0 | Persistência de dados |
| Hibernate | 6.x | ORM |
| H2 Database | 2.x | Banco de dados em memória |
| MapStruct | 1.5.5 | Mapeamento de DTOs |
| Lombok | 1.18.32 | Redução de boilerplate |
| SpringDoc OpenAPI | 2.5.0 | Documentação Swagger |
| JUnit 5 | 5.x | Testes unitários |
| Mockito | 5.x | Mock de dependências |

---

## 🚀 Como Executar

### Pré-requisitos

- **Java 21** instalado ([Download](https://adoptium.net/))
- **Maven 3.9+** instalado ([Download](https://maven.apache.org/))

### Passos

```bash
# 1. Clone o repositório
git clone https://github.com/JonathanFink0612/Crud-Api-Java
cd pessoa-api

# 2. Compile o projeto
mvn clean install

# 3. Execute a aplicação
mvn spring-boot:run
```

A aplicação estará disponível em: **http://localhost:8080**

---

## 📖 Documentação da API

Após iniciar a aplicação, acesse:

| Recurso | URL |
|---|---|
| **Swagger UI** | http://localhost:8080/swagger-ui.html |
| **OpenAPI JSON** | http://localhost:8080/v3/api-docs |
| **H2 Console** | http://localhost:8080/h2-console |

> **H2 Console:** JDBC URL: `jdbc:h2:mem:pessoadb` · Usuário: `sa` · Senha: *(em branco)*

---

## 📋 Endpoints

### Pessoas

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/pessoas` | Criar uma nova pessoa |
| `GET` | `/pessoas` | Listar todas as pessoas |
| `GET` | `/pessoas/{id}` | Buscar pessoa por ID |
| `PUT` | `/pessoas/{id}` | Atualizar pessoa |
| `DELETE` | `/pessoas/{id}` | Deletar pessoa (e seus endereços) |

### Endereços

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/pessoas/{id}/enderecos` | Adicionar endereço à pessoa |
| `GET` | `/pessoas/{id}/enderecos` | Listar endereços da pessoa |
| `PUT` | `/pessoas/{id}/enderecos/{enderecoId}` | Atualizar endereço |
| `DELETE` | `/pessoas/{id}/enderecos/{enderecoId}` | Deletar endereço |

---

## 📦 Exemplos de Requisição

### Criar Pessoa

```http
POST /pessoas
Content-Type: application/json

{
  "nome": "João da Silva",
  "cpf": "529.982.247-25",
  "email": "joao.silva@email.com",
  "dataNascimento": "1990-05-15",
  "telefones": ["(11) 91234-5678", "(11) 3456-7890"]
}
```

**Resposta (201 Created):**
```json
{
  "id": 1,
  "nome": "João da Silva",
  "cpf": "52998224725",
  "email": "joao.silva@email.com",
  "dataNascimento": "1990-05-15",
  "telefones": ["(11) 91234-5678", "(11) 3456-7890"],
  "enderecos": [],
  "criadoEm": "2024-01-01T10:00:00",
  "atualizadoEm": "2024-01-01T10:00:00"
}
```

### Adicionar Endereço

```http
POST /pessoas/1/enderecos
Content-Type: application/json

{
  "logradouro": "Rua das Flores",
  "numero": "123",
  "complemento": "Apto 42",
  "bairro": "Centro",
  "cidade": "São Paulo",
  "estado": "SP",
  "cep": "01310100",
  "principal": true
}
```

---

## ✅ Regras de Negócio

- **CPF único:** não é permitido cadastrar duas pessoas com o mesmo CPF
- **CPF aceita formatação:** pode ser enviado como `529.982.247-25` ou `52998224725`
- **Endereço principal automático:** o primeiro endereço cadastrado torna-se principal automaticamente
- **Um principal por vez:** ao marcar um endereço como principal, os demais são automaticamente desmarcados
- **Exclusão em cascata:** ao deletar uma pessoa, todos os seus endereços são excluídos
- **Endereço pertence à pessoa:** endpoints de endereço validam se o endereço pertence à pessoa informada na URL

---

## 🧪 Testes

```bash
# Executar todos os testes
mvn test

# Executar com relatório de cobertura (gerado em target/site/jacoco)
mvn test jacoco:report
```

### Cobertura dos Testes

- `PessoaServiceTest` — testes unitários da camada de serviço com Mockito
- `PessoaControllerTest` — testes de integração da camada web com MockMvc

---

## 🏗️ Estrutura do Projeto

```
pessoa-api/
├── src/
│   ├── main/
│   │   ├── java/com/api/pessoa/
│   │   │   ├── config/           # Configurações (OpenAPI)
│   │   │   ├── controller/       # Controllers REST
│   │   │   ├── dto/
│   │   │   │   ├── request/      # DTOs de entrada
│   │   │   │   └── response/     # DTOs de saída
│   │   │   ├── entity/           # Entidades JPA
│   │   │   ├── exception/        # Exceções e handler global
│   │   │   ├── mapper/           # Mappers MapStruct
│   │   │   ├── repository/       # Repositórios Spring Data
│   │   │   └── service/
│   │   │       └── impl/         # Implementações dos serviços
│   │   └── resources/
│   │       ├── application.properties
│   │       └── data.sql          # Dados iniciais para dev
│   └── test/
│       └── java/com/api/pessoa/
│           ├── controller/       # Testes de controller
│           └── service/          # Testes de serviço
└── pom.xml
```

---

## 🔒 Tratamento de Erros

Todos os erros seguem o padrão:

```json
{
  "timestamp": "2024-01-01T10:00:00",
  "status": 404,
  "erro": "Recurso Não Encontrado",
  "mensagem": "Pessoa não encontrada com o ID: 99",
  "caminho": "/pessoas/99"
}
```

Erros de validação incluem detalhes por campo:

```json
{
  "timestamp": "2024-01-01T10:00:00",
  "status": 400,
  "erro": "Erro de Validação",
  "mensagem": "Um ou mais campos possuem valores inválidos.",
  "caminho": "/pessoas",
  "errosCampo": [
    { "campo": "nome", "mensagem": "Nome é obrigatório" },
    { "campo": "cpf", "mensagem": "CPF inválido" }
  ]
}
```

| Código | Situação |
|---|---|
| `201` | Recurso criado com sucesso |
| `204` | Recurso deletado com sucesso |
| `400` | Dados inválidos / Validação |
| `404` | Recurso não encontrado |
| `422` | Violação de regra de negócio |
| `500` | Erro interno inesperado |
