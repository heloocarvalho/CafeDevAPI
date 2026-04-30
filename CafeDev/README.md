CafeDev - Sistema de Gerenciamento de Cafeteria

Este projeto é uma API RESTful desenvolvida em **Spring Boot** para gerenciar os clientes e os pedidos de uma cafeteria. O sistema permite cadastrar clientes, registrar pedidos vinculados a esses clientes e realizar buscas específicas.

Tecnologias Utilizadas
* **Java 17**
* **Spring Boot** (Web, Data JPA, Validation)
* **MySQL** (Banco de Dados Relacional)
* **Hibernate** (Mapeamento Objeto-Relacional)
* **SpringDoc / Swagger** (Documentação da API)



Arquitetura MVC (Model-View-Controller)
O projeto foi estruturado seguindo o padrão arquitetural MVC adaptado para APIs REST:

* **Model (Modelo):** Representado pelas nossas entidades na pasta `entities` (`Cliente.java` e `Pedido.java`). É a camada responsável por representar os dados e as regras de negócio que vão para o banco de dados.
* **View (Visão):** Como é uma API REST, a "View" não é uma tela HTML dentro do Java, mas sim as respostas em formato **JSON** que a API devolve (que podem ser consumidas pelo Swagger, Postman ou por um Front-end em HTML/JS).
* **Controller (Controlador):** Representado pelas classes na pasta `controllers` (`ClienteController.java` e `PedidoController.java`). É a camada que recebe as requisições HTTP (GET, POST, PUT, DELETE), repassa para os Services e devolve a resposta adequada.



Design Patterns (Padrões de Projeto) Utilizados

1. **DTO (Data Transfer Object):** Utilizamos as classes `ClienteDto` e `PedidoDto` para transferir dados entre o cliente (front-end) e o servidor. Isso garante segurança, pois não expomos nossas Entidades do banco de dados diretamente, e evita problemas de loop infinito (Serialização) em relacionamentos bidirecionais.

2. **Repository Pattern:**
   O acesso ao banco de dados foi isolado nas interfaces `ClienteRepository` e `PedidoRepository`. O Spring Data JPA implementa esse padrão automaticamente, fornecendo métodos prontos (`save`, `findById`, `delete`) sem precisarmos escrever SQL manualmente.

3. **Injeção de Dependências (Dependency Injection):**
   Utilizado em todo o projeto através da anotação `@Autowired`. O Spring gerencia o ciclo de vida dos objetos (como injetar o `Repository` no `Service`, e o `Service` no `Controller`), diminuindo o acoplamento entre as classes.



Validações de Dados
Para garantir a integridade dos dados antes de chegarem ao banco, utilizamos o **Jakarta Validation** diretamente nas entidades:

* **`@NotBlank`**: Usado no nome e email do Cliente, e na descrição do Pedido. Garante que o campo não venha nulo e nem em branco.
* **`@Email`**: Garante que o usuário digite um formato de e-mail válido (ex: `usuario@email.com`).
* **`@NotNull`**: Usado no valor total e data do pedido, para que nunca sejam vazios.
* **`@Positive`**: Usado no `valorTotal` do Pedido, garantindo que não seja possível registrar um pedido com valor zero ou negativo.



Relacionamento de Entidades
O sistema possui um relacionamento **Many-to-One (Muitos para Um)**.
* **Um Cliente** pode ter **Muitos Pedidos** (`@OneToMany`).
* **Muitos Pedidos** pertencem a **Um Cliente** (`@ManyToOne`), gerando a chave estrangeira `cliente_id` na tabela de pedidos.



Como testar a API (Swagger)
A documentação da API foi gerada automaticamente pelo Swagger. 
Com a aplicação rodando, acesse no navegador:
`http://localhost:8080/swagger-ui.html`

Lá é possível testar todos os endpoints de Clientes e Pedidos.