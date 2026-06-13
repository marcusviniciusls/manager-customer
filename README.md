# 🧾 Manager Customer API

API REST para gerenciamento de clientes, desenvolvida com **Spring Boot**, **JPA/Hibernate** e banco de dados **H2 em memória**.
Projeto desenvolvido como parte do processo seletivo da **FIAP**.

---

## 📋 Sumário

- [Sobre o Projeto](#sobre-o-projeto)
- [Tecnologias](#tecnologias)
- [Arquitetura](#arquitetura)
- [Modelo de Banco de Dados](#modelo-de-banco-de-dados)
- [Estrutura de Pastas](#estrutura-de-pastas)
- [Endpoints da API](#endpoints-da-api)
- [Como Executar](#como-executar)
- [Configurações](#configurações)
- [Console H2](#console-h2)

---

## 📌 Sobre o Projeto

O **Manager Customer** é uma API RESTful que permite o cadastro e consulta de clientes, categorizados por tipo (Pessoa Física ou Pessoa Jurídica). A aplicação utiliza banco de dados em memória H2, com dados iniciais carregados automaticamente via `DataLoader` ao subir a aplicação.

### Funcionalidades

- Listar todos os clientes com seus tipos
- Buscar cliente por ID
- Banco de dados pré-populado com dados de exemplo
- Console web H2 para visualização do banco em tempo real

---

## 🛠️ Tecnologias

| Tecnologia | Versão | Finalidade |
|---|---|---|
| Java | 25 | Linguagem principal |
| Spring Boot | 3.x | Framework principal |
| Spring Data JPA | 3.x | Mapeamento objeto-relacional |
| Hibernate | 7.4.1 | Implementação JPA |
| H2 Database | 2.4.240 | Banco em memória |
| Lombok | Latest | Redução de boilerplate |
| Maven | 3.x | Gerenciamento de dependências |

---

## 🏗️ Arquitetura

```
┌─────────────────────────────────────────────┐
│                   Cliente                    │
│              (Postman / Browser)             │
└──────────────────────┬──────────────────────┘
                       │ HTTP Request
                       ▼
┌─────────────────────────────────────────────┐
│              CustomerController              │
│          GET /customers                      │
│          GET /customers/{id}                 │
└──────────────────────┬──────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────┐
│            CustomerRepository               │
│         (Spring Data JPA)                   │
│    extends JpaRepository<Customer, Long>    │
└──────────────────────┬──────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────┐
│              H2 Database (memória)           │
│    ┌────────────────┐  ┌─────────────────┐  │
│    │   TB_CUSTOMER  │  │ TB_TYPE_CUSTOMER │  │
│    └────────────────┘  └─────────────────┘  │
└─────────────────────────────────────────────┘
                       ▲
                       │ Carga inicial
┌─────────────────────────────────────────────┐
│               DataLoader                    │
│     (CommandLineRunner — roda ao subir)     │
└─────────────────────────────────────────────┘
```

### Camadas da aplicação

**Controller** — recebe as requisições HTTP, delega ao Repository e retorna o `ResponseEntity` com o status adequado (`200 OK` ou `404 Not Found`).

**Repository** — interface que estende `JpaRepository`, fornecendo automaticamente os métodos `findAll()` e `findById()` sem necessidade de implementação manual.

**Entities** — classes Java anotadas com `@Entity` que são mapeadas para tabelas pelo Hibernate. `Customer` possui relacionamento `@ManyToOne` com `TypeCustomer`.

**DataLoader** — componente `CommandLineRunner` que popula o banco de dados com registros iniciais toda vez que a aplicação sobe.

---

## 🗄️ Modelo de Banco de Dados

```
┌──────────────────────────────────┐
│         TB_TYPE_CUSTOMER         │
├──────────────────┬───────────────┤
│ id               │ BIGINT (PK)   │
│ description      │ VARCHAR       │
└──────────────────┴───────────────┘
          │
          │ 1
          │
          │ N
┌─────────▼────────────────────────┐
│           TB_CUSTOMER            │
├──────────────────┬───────────────┤
│ id               │ BIGINT (PK)   │
│ name             │ VARCHAR       │
│ document_number  │ VARCHAR       │
│ telephone        │ VARCHAR       │
│ email            │ VARCHAR       │
│ type_customer_id │ BIGINT (FK)   │
└──────────────────┴───────────────┘
```

### Relacionamento

`TypeCustomer` → `Customer` é um relacionamento **Um para Muitos (1:N)**:
- Um tipo de cliente pode ter vários clientes vinculados
- Cada cliente pertence a exatamente um tipo
- Mapeado via `@ManyToOne` + `@JoinColumn(name = "type_customer_id")` na entidade `Customer`

### Dados iniciais (DataLoader)

| TypeCustomer | Descrição |
|---|---|
| 1 | Pessoa Física |
| 2 | Pessoa Jurídica |

| Customer | Nome | Documento | Tipo |
|---|---|---|---|
| 1 | Adriano Silva | 46751899890 | Pessoa Física |
| 2 | Empresa Têxtil | 82705674000156 | Pessoa Jurídica |

---

## 📁 Estrutura de Pastas

```
manager-customer/
├── src/
│   ├── main/
│   │   ├── java/com/fiap/manager_customer/
│   │   │   ├── ManagerCustomerApplication.java   # Ponto de entrada
│   │   │   ├── config/
│   │   │   │   └── DataLoader.java               # Carga inicial do banco
│   │   │   ├── controller/
│   │   │   │   └── CustomerController.java       # Endpoints REST
│   │   │   ├── entities/
│   │   │   │   ├── Customer.java                 # Entidade cliente
│   │   │   │   └── TypeCustomer.java             # Entidade tipo de cliente
│   │   │   └── repository/
│   │   │       ├── CustomerRepository.java       # Repositório JPA
│   │   │       └── TypeCustomerRepository.java   # Repositório JPA
│   │   └── resources/
│   │       └── application.properties            # Configurações
│   └── test/
│       └── java/com/fiap/manager_customer/
│           └── ManagerCustomerApplicationTests.java
├── pom.xml                                       # Dependências Maven
└── README.md
```

---

## 🚀 Endpoints da API

### Base URL
```
http://localhost:8080
```

### `GET /customers`

Retorna a lista de todos os clientes cadastrados.

**Request:**
```http
GET http://localhost:8080/customers
```

**Response `200 OK`:**
```json
[
    {
        "id": 1,
        "name": "Adriano Silva",
        "documentNumber": "46751899890",
        "telephone": "11993527709",
        "email": "teste@teste.com.br",
        "typeCustomer": {
            "id": 1,
            "description": "Pessoa Física"
        }
    },
    {
        "id": 2,
        "name": "Empresa Têxtil",
        "documentNumber": "82705674000156",
        "telephone": "1980738932",
        "email": "empresa.textil@teste.com.br",
        "typeCustomer": {
            "id": 2,
            "description": "Pessoa Jurídica"
        }
    }
]
```

---

### `GET /customers/{id}`

Retorna um cliente específico pelo ID.

**Request:**
```http
GET http://localhost:8080/customers/1
```

**Response `200 OK`:**
```json
{
    "id": 1,
    "name": "Adriano Silva",
    "documentNumber": "46751899890",
    "telephone": "11993527709",
    "email": "teste@teste.com.br",
    "typeCustomer": {
        "id": 1,
        "description": "Pessoa Física"
    }
}
```

**Response `404 Not Found`** (ID inexistente):
```json

```

---

## ▶️ Como Executar

### Pré-requisitos

- Java 17+ instalado
- Maven instalado (ou usar o wrapper `mvnw` incluso no projeto)

### Passos

**1. Clonar o repositório**
```bash
git clone https://github.com/marcusviniciusls/manager-customer.git
cd manager-customer
```

**2. Executar a aplicação**
```bash
# Com Maven instalado
mvn spring-boot:run

# Ou com o wrapper do projeto (sem precisar do Maven instalado)
./mvnw spring-boot:run       # Linux/Mac
mvnw.cmd spring-boot:run     # Windows
```

**3. Verificar se subiu corretamente**

O log deve exibir:
```
Tomcat started on port(s): 8080
Started ManagerCustomerApplication in X seconds
```

**4. Testar no Postman ou navegador**
```
GET http://localhost:8080/customers
GET http://localhost:8080/customers/1
```

---

## ⚙️ Configurações

Arquivo `src/main/resources/application.properties`:

```properties
spring.application.name=jpa-spring

# Datasource H2 em memória
spring.datasource.url=jdbc:h2:mem:fiapdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Console H2
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

| Propriedade | Valor | Descrição |
|---|---|---|
| `datasource.url` | `jdbc:h2:mem:fiapdb` | Banco em memória (zerado ao encerrar) |
| `ddl-auto` | `create-drop` | Cria tabelas ao iniciar, apaga ao encerrar |
| `show-sql` | `true` | Exibe queries SQL no console |
| `format_sql` | `true` | Formata o SQL para melhor leitura |
| `h2.console.enabled` | `true` | Habilita interface web do banco |

---

## 🖥️ Console H2

Com a aplicação rodando, acesse o console web do banco de dados:

```
http://localhost:8080/h2-console
```

**Credenciais de acesso:**

| Campo | Valor |
|---|---|
| Driver Class | `org.h2.Driver` |
| JDBC URL | `jdbc:h2:mem:fiapdb` |
| User Name | `sa` |
| Password | *(vazio)* |

No console você pode executar queries SQL diretamente:
```sql
SELECT * FROM TB_CUSTOMER;
SELECT * FROM TB_TYPE_CUSTOMER;
SELECT c.*, t.description FROM TB_CUSTOMER c JOIN TB_TYPE_CUSTOMER t ON c.TYPE_CUSTOMER_ID = t.ID;
```

---

## 📦 Dependências (pom.xml)

```xml
<!-- API REST -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- JPA + Hibernate -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<!-- Banco H2 em memória -->
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>

<!-- Lombok (getters, setters, builders) -->
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <optional>true</optional>
</dependency>

<!-- Testes -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-test</artifactId>
    <scope>test</scope>
</dependency>
```

---

## 👨‍💻 Autor

Desenvolvido por **Marcus Vinícius** como parte do processo seletivo da **FIAP**.

---

## 📄 Licença

Este projeto está sob a licença MIT.
