# Shop Backend

E-commerce product REST API by Sujith, using Java 21, Spring Boot, Spring Data JPA and MySQL.

## Run

Needs JDK 21 and Maven (IntelliJ IDEA includes Maven). No database install is needed.

```bash
mvn spring-boot:run
```

On first start, the products from https://fakestoreapi.com/products are saved into a local H2 database in the `data/` folder. Then open http://localhost:8080/api/products?size=20

To use MySQL instead, set `DB_PASSWORD` and add `-Dspring-boot.run.profiles=mysql`.

## Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/products` | Create a product |
| GET | `/api/products?page=0&size=5&sort=price,desc` | List products |
| GET | `/api/products/{id}` | Get one product |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |
| GET | `/api/fakestore/products` | List FakeStore sample products |
| GET | `/api/fakestore/products/{id}` | Get one FakeStore product |

## Sample request body

```json
{
  "title": "USB Keyboard",
  "price": 799.00,
  "description": "Wired keyboard",
  "category": "electronics",
  "image": "https://example.com/keyboard.jpg"
}
```
