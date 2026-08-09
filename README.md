Expense Tracker API

Technologies
- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Docker

Features
- Create expenses
- Update expenses
- Delete expenses
- List expenses
- Validation


## Prerequisites

Make sure you have the following installed on your machine:

* **Docker & Docker Compose**
* **Git**

> **Note:** If you have a local MySQL service running natively on your host machine, stop it before launching Docker to avoid port conflicts on `3306`:
> ```bash
>  systemctl stop mysql
> 
> ```
>
> 
## How to run:
### 1. Clone the Repository

```bash
git clone https://github.com/RuanWs/Expense_Tracker
cd expense


```

### 2. Start the Application

```bash
 docker compose up
 
 ```



**Access Interactive API Docs (Swagger UI):**
   Open your browser and navigate to:
   `http://localhost:8080/swagger-ui.html`

or use Postman endpoint:

`http://localhost:8080/expenses`

