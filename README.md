# Desafio Técnico: API de Transações (Stone)

## Contexto

Este projeto é uma API RESTful desenvolvida em Java com Spring Boot, simulando o recebimento de transações financeiras (como uma maquininha de cartão enviando dados para o servidor).

O foco principal é a **Validação Estrita de Dados** e a **Padronização de Respostas**. Em sistemas de pagamento, dados inválidos ("Lixo") não podem entrar no sistema, e erros devem ser reportados com clareza absoluta.

## 🚀 Requisitos Funcionais

1.  **Registrar Transação (`POST /transactions`):**
    * Receber: Valor, Descrição, Nome do Portador.
    * Validar:
        * Valor deve ser positivo e não nulo.
        * Descrição não pode ser vazia e deve ter limite de caracteres (ex: 140).
        * Nome do portador não pode ser vazio.
    * Persistir no banco de dados com data/hora automática.
    * Retornar os dados salvos com status `201 Created`.

2.  **Tratamento de Erros:**
    * Se a validação falhar, retornar `400 Bad Request` com uma lista detalhada de quais campos estão errados.

## 🛠️ Tecnologias Utilizadas

* **Java 17**
* **Spring Boot 3**
* **Spring Data JPA**
* **H2 Database**
* **Lombok**
* **Spring Validation (Hibernate Validator)**

## Payload de Exemplo

```json
{
  "amount": 150.50,
  "description": "Almoço de Equipe",
  "cardholderName": "JOAO SILVA"
}
