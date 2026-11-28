# API REST de Produtos com Spring Boot

API REST para cadastro e consulta de produtos (CRUD), desenvolvida com **Spring Boot**, **JPA/Hibernate** e **SQLite**, como parte do curso **Java Moderno**, do professor Arnaldo Sousa (Udemy).

---

## Funcionalidades

- Cadastrar, listar, buscar, atualizar e remover produtos
- Buscas por nome (exata, contendo, começando com, terminando com)
- Busca combinada por nome e status
- Validação dos dados de entrada (Bean Validation)
- Persistência em banco SQLite (sem necessidade de instalar servidor de banco)

## Tecnologias

| Tecnologia | Uso |
|---|---|
| Java 22 | Linguagem |
| Spring Boot 4 | Framework principal |
| Spring Web MVC | Endpoints REST |
| Spring Data JPA / Hibernate | Persistência e consultas |
| SQLite (`sqlite-jdbc`) | Banco de dados |
| Hibernate Community Dialects | Dialeto do SQLite |
| Bean Validation | Validação dos campos |
| Maven | Build e dependências |

## Arquitetura

O projeto segue a divisão em camadas:

```
com.produtoapi
├── controller   # Endpoints REST (ProdutoController)
├── service      # Regras de negócio (ProdutoService)
├── repository   # Acesso a dados (ProdutoRepository)
└── model        # Entidade (Produto)
```

## Pré-requisitos

- JDK 22
- Maven 3.9+ (ou use o `mvnw` incluso)

## Como executar

```bash
git clone https://github.com/KauaCavalcanteM/Projeto_SpringBoot_CRUD.git
cd Projeto_SpringBoot_CRUD
./mvnw spring-boot:run
```

A API ficará disponível em `http://localhost:8080`. O arquivo do banco (`meu_banco_de_dados.db`) é criado automaticamente na primeira execução.

### Configuração (`application.properties`)

```properties
spring.datasource.url=jdbc:sqlite:meu_banco_de_dados.db
spring.datasource.driver-class-name=org.sqlite.JDBC
spring.jpa.database-platform=org.hibernate.community.dialect.SQLiteDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Endpoints

Base: `/produtos`

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/produtos` | Cadastra um produto |
| `GET` | `/produtos` | Lista todos os produtos |
| `GET` | `/produtos/{id}` | Busca um produto pelo id |
| `PUT` | `/produtos/{id}` | Atualiza um produto |
| `DELETE` | `/produtos/{id}` | Remove um produto |
| `GET` | `/produtos/buscarPorNome?valor=` | Nome exato |
| `GET` | `/produtos/buscarPorNomeContendo?valor=` | Nome que contém o texto |
| `GET` | `/produtos/buscarPorNomeComecandoCom?valor=` | Nome que começa com o texto |
| `GET` | `/produtos/buscarPorNomeTerminandoCom?valor=` | Nome que termina com o texto |
| `GET` | `/produtos/buscarPorNomeEStatus?valor=&status=` | Nome e status combinados |

## Exemplo de uso

**Cadastrar um produto**

```bash
curl -X POST http://localhost:8080/produtos \
  -H "Content-Type: application/json" \
  -d '{"nome": "Teclado Gamer", "preco": 199.90, "quantidade": 10, "status": "ATIVO"}'
```

**Resposta**

```json
{
  "id": 1,
  "nome": "Teclado Gamer",
  "preco": 199.90,
  "quantidade": 10,
  "status": "ATIVO"
}
```

**Buscar por nome contendo**

```bash
curl "http://localhost:8080/produtos/buscarPorNomeContendo?valor=Tec"
```

Também é possível testar todos os endpoints pelo Postman.

## Modelo de dados

| Campo | Tipo | Observação |
|---|---|---|
| `id` | Long | Gerado automaticamente |
| `nome` | String | Obrigatório |
| `preco` | Double | |
| `quantidade` | Integer | |
| `status` | String | |

## O que aprendi

- Estruturação de uma API REST em camadas (controller, service, repository)
- Consultas derivadas do nome dos métodos no Spring Data JPA
- Uso do SQLite com JPA/Hibernate (estratégia de `id` com `IDENTITY`)
- Tratamento de erros comuns (`@PathVariable`, CORS, mapeamento de URLs)
- Testes de endpoints com Postman

## Próximos passos

- [ ] Tratamento global de exceções (`@ControllerAdvice`)
- [ ] Paginação e ordenação das listagens
- [ ] Documentação com Swagger/OpenAPI
- [ ] Testes automatizados
- [ ] Front-end consumindo a API

## Autor

**Kauã Cavalcante**
GitHub: [@KauaCavalcanteM](https://github.com/KauaCavalcanteM)

## Licença

Projeto desenvolvido para fins de estudo.
