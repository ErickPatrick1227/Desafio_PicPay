# Desafio PicPay

API de pagamentos inspirada no PicPay, feita como desafio de back-end: carteiras digitais e transferências entre usuários, com validação de regras, autorização externa e notificação.

## O que ele faz

- **Cria carteiras** (`POST /wallets`) com nome completo, CPF/CNPJ, e-mail, senha e tipo de carteira — `common` (usuário comum) ou `merchant` (lojista). O saldo começa em zero.
- **Transfere valores** (`POST /transfers`) entre carteiras, com as seguintes regras:
  - lojistas (`merchant`) não podem enviar transferências;
  - o pagador precisa ter saldo suficiente;
  - a transferência precisa ser autorizada por um serviço externo de autorização;
  - após a transferência, uma notificação é enviada de forma assíncrona por um serviço externo de notificação.
- **Validação dos dados de entrada** com Bean Validation (por exemplo: valor mínimo de R$ 0,01 e campos obrigatórios).
- **Tratamento de erros** com respostas próprias para cada regra violada (saldo insuficiente, tipo de carteira não permitido, transferência não autorizada, carteira não encontrada, dados duplicados).
- Os tipos de carteira (`common` e `merchant`) são criados automaticamente na inicialização.

## Stack

- **Java 21** + **Spring Boot 4.0.1**
- Spring Web MVC, Spring Data JPA, Bean Validation
- **Spring Cloud OpenFeign** (clientes HTTP dos serviços externos de autorização e notificação)
- **MySQL** (`picpaydb`)
- **Docker Compose** (banco de dados)
- Maven Wrapper (`mvnw`)

## Endpoints principais

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/wallets` | Cria uma carteira |
| `POST` | `/transfers` | Faz uma transferência entre carteiras |

**Criar carteira** — `POST /wallets`:

```json
{
  "fullName": "Maria Silva",
  "cpfCnpj": "12345678900",
  "email": "maria@email.com",
  "password": "sua-senha",
  "walletType": "common"
}
```

**Transferir** — `POST /transfers`:

```json
{
  "value": 50.00,
  "payer": 1,
  "payee": 2
}
```

Os serviços externos de autorização e notificação são consultados nas URLs configuradas em `application.properties` (`client.authorization-service.url` e `client.notification-service.url`) — hoje apontam para mocks de teste (Beeceptor).

## Como rodar

**Pré-requisitos:** JDK 21 e Docker.

```bash
# 1. Suba o MySQL com o Docker Compose
docker compose -f docker/docker-compose.yml up -d

# 2. Ajuste src/main/resources/application.properties:
#    - usuário e senha do MySQL
#    - URLs dos serviços de autorização e notificação

# 3. Rode a aplicação
./mvnw spring-boot:run
```

A API sobe na porta padrão do Spring Boot (8080 — nenhuma porta está configurada no `application.properties`).

> Atenção: o `docker-compose.yml` cria o banco com o nome `picpaydbd`, mas o `application.properties` conecta em `picpaydb`. Alinhe os dois nomes antes de rodar.

## Estrutura do projeto

```
src/main/java/com/PicPay_Desafio/
├── PicPayDesafioApplication.java
├── client/      # Feign clients: autorização e notificação
├── config/      # DataLoader (cria os tipos de carteira)
├── controller/  # TransferController, WalletController, RestExceptionHandler
├── entity/      # Wallet, WalletType, Transfer
├── exception/   # Exceções de regra de negócio
├── repository/  # Repositórios JPA
└── service/     # TransferService, WalletService, AuthorizationService, NotificationService
docker/
└── docker-compose.yml  # MySQL 8.0
```

## Observações

- O projeto tem apenas o teste de contexto do Spring (`PicPayDesafioApplicationTests`).
- Não há autenticação nesta API: qualquer cliente pode chamar os endpoints.

---

Feito por [Erick Patrick](https://github.com/ErickPatrick1227) — [LinkedIn](https://www.linkedin.com/in/erickpatrick0)
