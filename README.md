# 💄 Makeup Inventory API

Backend i ndërtuar me **Spring Boot 3**, për menaxhimin e produkteve, kategorive, furnitorëve dhe përdoruesve.  
Përdor **JWT Authentication** dhe **Role-based Access (ADMIN/USER)**.

---

## 🚀 Teknologjitë
- Java 17, Spring Boot 3.5.5
- Spring Web, Spring Data JPA, Spring Security
- PostgreSQL
- JWT (JSON Web Tokens)
- Lombok
- Actuator

---

## ⚙️ Startimi i projektit
1. Krijo DB `makeup_inventory` në PostgreSQL.
2. Konfiguro `application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/makeup_inventory
   spring.datasource.username=postgres
   spring.datasource.password=postgres
   spring.jpa.hibernate.ddl-auto=update
Run aplikacionin:

bash
Copy code
mvn spring-boot:run
Kontrollo:

http
Copy code
GET http://localhost:9090/actuator/health
🔑 Kredenciale default
username: admin

password: admin123

role: ROLE_ADMIN

Seeder krijon gjithashtu kategori & produkte testuese.

📌 Endpointet kryesore
Auth
POST /auth/register → regjistrim user

POST /auth/login → login (kthen JWT token)

Products
GET /api/products → merr të gjitha produktet

GET /api/products/page?page=0&size=5 → pagination

POST /api/products → krijon produkt (ADMIN)

PUT /api/products/{id} → përditëson produkt (ADMIN)

DELETE /api/products/{id} → fshin produkt (ADMIN)

Categories & Suppliers
CRUD + pagination të njëjtë si tek Products

Users (ADMIN only)
GET /api/users

GET /api/users/{id}

DELETE /api/users/{id}

✅ Përfundim
Projekti mbulon:

CRUD

JWT Auth

Role-based access

Pagination

Seeder (admin + të dhëna test)

Actuator (health/info)