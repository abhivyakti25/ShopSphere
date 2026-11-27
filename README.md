# ShopSphere – E-Commerce & Order Management System

Java 17 | Spring Boot 3 | Spring Security | Spring Data JPA | Hibernate | MySQL | JWT | Swagger

## Quick start on Windows

### Requirements
- JDK 17 installed and available in PATH (`java -version` should work).
- MySQL 8 installed and running.
- Internet connection for the first launch (the included `mvnw.cmd` downloads Apache Maven automatically).

### Run the application
1. Open the `ShopSphere` folder.
2. Double-click `RUN-SHOPSPHERE.bat`.
3. Enter your MySQL root password when prompted. If your MySQL root account has no password, press Enter.
4. Wait for Spring Boot to start. The first launch downloads Maven and project dependencies, so it can take a few minutes.
5. Open Swagger UI: http://localhost:8080/swagger-ui/index.html

You can also run it from PowerShell inside this folder:

```powershell
.\mvnw.cmd spring-boot:run
```

For the PowerShell command, first set the MySQL password in `src/main/resources/application.properties` by replacing `YOUR_MYSQL_PASSWORD`, or set the `DB_PASSWORD` environment variable for that terminal session.

## Features
- Customer registration/login with JWT
- ADMIN/CUSTOMER role-based authorization
- Product and category CRUD
- Cart management and order placement
- Order history and status tracking
- Inventory deduction inside transactional order placement
- Validation and global exception handling
- Swagger UI documentation

## Main endpoints
- POST `/api/auth/register`, POST `/api/auth/login`
- GET `/api/products`, GET `/api/products/{id}`
- ADMIN: POST `/api/admin/categories`, POST/PUT/DELETE `/api/admin/products`
- GET `/api/categories`
- CUSTOMER: GET `/api/cart`, POST `/api/cart/items`, DELETE `/api/cart/items/{id}`
- CUSTOMER: POST `/api/orders`, GET `/api/orders/my`
- ADMIN: GET `/api/orders/admin`, PATCH `/api/orders/admin/{id}/status?value=SHIPPED`

Send the JWT in Postman as `Authorization: Bearer <token>`. Product creation JSON:
`{"name":"Mouse","description":"Wireless mouse","price":599.00,"stock":10,"categoryId":1}`.
Cart JSON: `{"productId":1,"quantity":2}`.

Registration creates CUSTOMER accounts. To create an admin for local testing, register normally, then run:
```sql
UPDATE users SET role='ADMIN' WHERE email='your-email@example.com';
```
Log in again to receive an ADMIN JWT. Never commit real credentials or production secrets.

This is a learning project. Run through the endpoints and test the complete flows before listing all features as implemented on your resume.
