# Expense Tracker API

A RESTful API for managing personal expenses, built with Java and Spring Boot and containerized with Docker.

## Technologies

* Java 21
* Spring Boot
* Spring Data JPA
* MySQL
* Docker
* Docker Compose

## Features

* Create expenses
* List expenses
* Update expenses
* Delete expenses
* Request validation
* Interactive API documentation with Swagger UI

## Prerequisites

Make sure you have:

* Git
* Docker

No local MySQL installation is required. MySQL runs in Docker through Docker Compose.

## Running the Application

### 1. Clone the repository

```bash
git clone https://github.com/RuanWs/Expense_Tracker.git
cd Expense_Tracker
```

### 2. Start the application

```bash
docker compose up
```

Docker Compose will start the application and MySQL containers.

### 3. Access the API

The API will be available at:

```text
http://localhost:8080/expenses
```

### 4. Access Swagger UI

Interactive API documentation is available at:

```text
http://localhost:8080/swagger-ui/index.html
```

## API Endpoints

| Method | Endpoint         | Description       |
| ------ | ---------------- | ----------------- |
| GET    | `/expenses`      | List expenses     |
| POST   | `/expenses`      | Create an expense |
| PUT    | `/expenses/{id}` | Update an expense |
| DELETE | `/expenses/{id}` | Delete an expense |


## Exemplo de API

### GET — Listar despesas

**Resposta:**

```json
[
  {
    "id": 1,
    "name": "teste",
    "category": "categoriaTeste",
    "amount": 50.00,
    "localDate": "2026-09-26"
  }
]
```

### POST — Criar uma despesa

**Requisição:**

```json
{
  "name": "teste",
  "category": "categoriaTeste",
  "amount": 50.00
}
```


## Stopping the Application

Press `Ctrl+C` or run:

```bash
docker compose down
```
