# Orders API

Orders API is a Spring Boot service for managing customers, shipping addresses, and
customer orders. It combines order data from an external `/pedidos` service with product
data from an external `/items` service, while storing customer records in MongoDB.

The API includes:

- Customer CRUD operations
- Shipping address CRUD operations
- Order lookup and customer order listing


## Live Demo
- Demo: https://www.loom.com/share/8233bbcbc98b41e094af3f8d0d8d5bfb
- Architecture: https://www.loom.com/share/dcf50a045f6a4bf5bcc298dee9a6edaf
- APP: https://www.loom.com/share/db04699598494adcbb04fec9d554fdaa
## Cloud Deployment
Application is deployed in GCP cloud provider: https://orders-api-493267257543.us-central1.run.app
## Documentation
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- The Postman collection will be maintained in [`docs/`](docs/). It can be imported directly into Postman.


## Requirements

- Docker and Docker Compose, or
- Java 21 and Maven 3.9+
- MongoDB 7+ for a non-Docker local setup
## Run locally with Docker Compose

The Compose configuration starts MongoDB and the API:

```bash
docker compose up --build
```

Stop the containers with:

```bash
docker compose down
```

To remove the local MongoDB volume as well:

```bash
docker compose down -v
```

The API will be available at `http://localhost:8080`.

## Tests

Run the test suite:
```
mvn verify
```

## Main endpoints

| Resource | Endpoints |
| --- | --- |
| Customers | `POST /api/v1/customers`, `GET /api/v1/customers`, `GET /api/v1/customers/{userId}`, `PUT /api/v1/customers/{userId}`, `DELETE /api/v1/customers/{userId}` |
| Shipping addresses | `GET /api/v1/customers/{userId}/shipping-address`, `PUT /api/v1/customers/{userId}/shipping-address`, `DELETE /api/v1/customers/{userId}/shipping-address` |
| Orders | `GET /api/v1/orders`, `GET /api/v1/orders/{orderRef}`, `GET /api/v1/customers/{userId}/orders` |
| Search | `GET /api/v1/search/orders`, `GET /api/v1/search/items?query=...` |


## Technology stack

- Java 21
- Spring Boot 4
- Spring Data MongoDB
- MongoDB
- Maven
- Docker and Docker Compose