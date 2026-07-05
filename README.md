
# Financial System - Spring Boot (SpringBanco)

Este projeto é uma API RESTful completa desenvolvida com **Spring Boot** para o controle e gerenciamento de transações financeiras pessoais ou empresariais, permitindo o registro, consulta, atualização e exclusão de **Receitas** e **Despesas**.

O sistema conta com regras de negócio específicas, como o cálculo automatizado de impostos para receitas tributáveis, conversão de entidades via padrão DTO (Data Transfer Object) e persistência de dados em um banco de dados relacional **MariaDB** utilizando contêineres **Docker**.

---

## Tecnologias e Ferramentas Utilizadas

* **Java 17+** (ou versão utilizada no seu ambiente)
* **Spring Boot** (Core framework)
* **Spring Data JPA** (Persistência de dados e ORM)
* **Spring Web** (Construção dos endpoints RESTful)
* **MariaDB** (Banco de dados relacional)
* **Docker** (Ambiente isolado para o banco de dados)
* **Maven** (Gerenciador de dependências e automação de build)

---

## Arquitetura e Estrutura do Projeto

O projeto está organizado seguindo o padrão de camadas recomendado para ecossistemas Spring:

### 1. Camada de Modelo (`meu.projeto.springbanco.model`)
* **`Transacao`**: Classe abstrata mapeada com a estratégia de herança de tabela única (`InheritanceType.SINGLE_TABLE`). Possui uma coluna discriminadora chamada `tipo` no banco de dados.
* **`Receita`**: Entidade concreta que estende `Transacao`. Implementa a interface `Tributavel`, aplicando uma alíquota fixa de imposto de 10% (`0.1`) sobre o valor ganho.
* **`Despesa`**: Entidade concreta que estende `Transacao`, representando saídas de capital.
* **`Tributavel`**: Interface contendo o contrato para o método `calcularImposto()`.
* **`ValorInvalidoException`**: Exceção customizada para tratamento de validações de valores monetários ou operacionais.

### 2. Camada de Transferência de Dados (`meu.projeto.springbanco.dto`)
* **`TransacaoDTO`**: Objeto desacoplado da entidade de banco de dados, utilizado para trafegar os dados de forma segura nas requisições HTTP (`Request Body`) e respostas (`Response Body`).

### 3. Camada de Acesso a Dados (`meu.projeto.springbanco.repository`)
* **`TransacaoRepository`**: Interface que herda do `JpaRepository`, fornecendo todos os métodos prontos de CRUD e paginação integrados com o Hibernate.

### 4. Camada de Regras de Negócio (`meu.projeto.springbanco.service`)
* **`TransacaoService`**: Centraliza as regras de negócio do sistema. Realiza as conversões manuais entre entidades concretas (`Receita`/`Despesa`) e `TransacaoDTO`, além de gerenciar erros e chamadas ao repositório.

### 5. Camada de Controle/Exposição (`meu.projeto.springbanco.controller`)
* **`TransacaoController`**: Expõe as rotas REST da aplicação. Possui a anotação `@CrossOrigin(origins = "*")` configurada para permitir requisições de outras origens frontend sem bloqueios de CORS.

---

## Endpoints da API (Rotas HTTP)

O prefixo base para todas as chamadas da API é `/transacoes`.

| Método | Endpoint | Descrição | Exemplo de Payload (Request Body) |
| :--- | :--- | :--- | :--- |
| **GET** | `/transacoes` | Retorna uma lista com todas as transações (Receitas e Despesas) gravadas. | *Nenhum* |
| **GET** | `/transacoes/{id}` | Busca os detalhes de uma transação específica por meio do ID numérico. | *Nenhum* |
| **POST** | `/transacoes` | Cadastra uma nova transação financeira no sistema. O campo `tipo` aceita `"RECEITA"` ou `"DESPESA"`. | `{"descricao": "Salário Mensal", "valor": 5500.0, "data": "2026-07-05", "tipo": "RECEITA"}` |
| **PUT** | `/transacoes/{id}`| Atualiza as informações de uma transação existente com base no ID passado na URL. | `{"descricao": "Ajuste Internet", "valor": 120.0, "data": "2026-07-05", "tipo": "DESPESA"}` |
| **DELETE**| `/transacoes/{id}`| Remove em definitivo a transação correspondente ao ID informado. | *Nenhum* |

---

## Configuração do Ambiente com Docker e MariaDB

Para executar esta aplicação, você precisa subir uma instância do banco de dados MariaDB. 

### 1. Inicializando o Container MariaDB
Execute o comando abaixo no seu terminal para baixar a imagem oficial e inicializar o banco de dados configurado na porta padrão `3306`:

```bash
docker run -d \
  --name mariadb-container \
  -e MYSQL_ROOT_PASSWORD=suasenha \
  -e MYSQL_DATABASE=springbanco \
  -p 3306:3306 \
  mariadb
