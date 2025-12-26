# order-service-demo (20 tests)

A Spring Boot 3.x (Java 21) demo service designed specifically to showcase the **Test Quality Scanner (TQS)**.

## Why this demo works well
- Contains **20 tests** (15+ requested) across multiple classes
- Includes a mix of:
  - **behavioral unit tests** (multiple meaningful assertions)
  - **intentionally lightweight tests** (assertNotNull) to show “checkbox” patterns
  - **integration tests** annotated with `@SpringBootTest` for TQS integration-test detection

## Run tests
```bash
mvn clean test
```

## Run the service
```bash
mvn spring-boot:run
```

Endpoints:
- `POST /orders`
- `GET /orders/{id}`
- `POST /orders/{id}/cancel`

Example create request:
```json
{
  "customerTier": "REGULAR",
  "items": [
    {"sku": "ABC", "quantity": 2, "unitPriceCents": 2500}
  ]
}
```

## Run TQS against this repo (example)
```bash
java -jar <your-tqs-jar>.jar scan --path . --out tqs-report.xlsx
```

To demo PIT modes, change `tqs-config.yml` in the scanner project:
- `mode: git-diff`
- `mode: sampling`
- `mode: selective-tests`

Then re-run the scanner multiple times — Excel will append rows and include PIT mode metadata.
