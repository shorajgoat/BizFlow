# BizFlow

BizFlow is a Java 17 and Spring Boot REST backend for jewellery business operations.

## Implemented features

- JWT access/refresh authentication and BCrypt passwords
- ADMIN and STAFF authorization
- Products, categories, suppliers and customers
- Stocked purchases and transactional sales
- Customer due and settlement workflows
- Box orders and expenses
- Daily and monthly reports
- Paginated APIs and JPA product filtering
- Swagger/OpenAPI documentation
- PostgreSQL, Flyway and Docker Compose

## Built-in web interface

Spring Boot serves the bundled interface from `/` and `/index.html`; it uses the same-origin `/api` endpoints and requires a signed-in account. The interface supports inventory and category management, customer/supplier records, sales, purchases, customer due settlement, box-supply orders, expenses, daily reports and staff activation.

The UI only exposes workflows persisted by the backend. Sales can be recorded as cash, bank, QR or credit; selecting QR records the method but does not verify a payment with an external provider. Product images, customer reviews, printing/courier tracking, partial payments and configurable shop/invoice settings are not backend features and are not represented as working UI controls.

## Architecture

```text
HTTP -> Controller -> Service -> Repository -> PostgreSQL
                    |
                DTO validation
                    |
          Global exception response
```

The project uses package-by-feature organization: `auth`, `product`, `sale`, `purchase`, `customer`, `supplier`, `expense`, `boxorder`, `report`, `security`, `config`, and `exception`.

## Requirements

- Java 17
- Maven 3.9+
- PostgreSQL 16
- Docker with Docker Compose (optional)

## Configuration

Copy `.env.example` and set required values:

```bash
cp .env.example .env
```

Required variables:

- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`
- `JWT_SECRET`

Optional variables:

- `JWT_EXPIRATION`
- `JWT_REFRESH_EXPIRATION`
- `APP_CORS_ALLOWED_ORIGINS`
- `APP_ADMIN_USERNAME`
- `APP_ADMIN_PASSWORD`
- `APP_ADMIN_FULL_NAME`

## Run locally

```bash
mvnw.cmd spring-boot:run
```

Application: `http://localhost:8081`

Swagger UI: `http://localhost:8081/swagger-ui.html`

OpenAPI: `http://localhost:8081/v3/api-docs`

Health: `http://localhost:8081/actuator/health`

## Run with Docker Compose

```bash
POSTGRES_PASSWORD=choose-a-database-password JWT_SECRET=choose-a-long-random-secret docker compose up --build
```

PostgreSQL is internal to the Compose network and is not published to the host.
To bootstrap an ADMIN account:

```bash
POSTGRES_PASSWORD=choose-a-database-password JWT_SECRET=choose-a-long-random-secret APP_ADMIN_PASSWORD=choose-an-admin-password docker compose up --build
```

Staff accounts can be created and activated/deactivated through `/api/users/staff` and the bundled settings UI.
Automatic database backup/restore is not implemented; use PostgreSQL-native backup procedures.

## Testing

```bash
mvnw.cmd clean verify
```

The suite covers application startup and focused customer, sale, and registration-security behavior.

## API areas

- `/api/auth`
- `/api/products`
- `/api/categories`
- `/api/customers`
- `/api/suppliers`
- `/api/sales`
- `/api/purchases`
- `/api/box-orders`
- `/api/expenses`
- `/api/reports`

Common operations include:

| Method | Endpoint | Purpose |
|---|---|---|
| `POST` | `/api/auth/login` | Authenticate and receive access/refresh tokens |
| `GET`, `POST`, `PUT`, `DELETE` | `/api/products` | Manage products and inventory |
| `GET`, `POST`, `PUT`, `DELETE` | `/api/categories` | Manage flat product categories |
| `POST` | `/api/sales` | Record a sale and deduct stock |
| `POST` | `/api/purchases` | Record a purchase and increase stock |
| `POST` | `/api/customers/{id}/settle-due?amount=...` | Settle an existing customer due |
| `POST` | `/api/box-orders` | Create an order for box supplies |
| `PATCH` | `/api/box-orders/{id}/status?status=...` | Update a box order (`PENDING`, `RECEIVED`, or `CANCELLED`) |
| `GET` | `/api/reports/daily?date=YYYY-MM-DD` | Read daily sales, expense and net-profit totals (ADMIN) |

Interactive API documentation is available at `/swagger-ui.html`.
