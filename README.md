# naslovi

Mikrostoritev projekta PRPO. Hrani lokalno kopijo Registra naslovov GURS za izbrane občine in pove, kateri naslovi in stanovanja so v pravokotniku na zemljevidu.

Lastnik: Gašper. Kliče jo storitev `obmocja`, sama kliče GURS samo ob uvozu.

## Zagon

Potrebuješ Javo 25 in zagnan Docker (Dev Services sam zažene PostgreSQL).

```bash
./mvnw install -DskipTests
./mvnw quarkus:dev -pl :naslovi-api
```

- API: <http://localhost:8081/v1>, Swagger UI: <http://localhost:8081/q/swagger-ui>
- uvoz občine: `curl -i -X POST localhost:8081/v1/uvozi -H 'Content-Type: application/json' -d '{"obcina":"Šentjur"}'`

Baza iz Dev Services se ob ustavitvi izbriše. Za trajne podatke uporabi `docker compose up -d --build`.

## Testi

```bash
./mvnw verify
```

## Nastavitve

| Okoljska spremenljivka | Pomen |
| --- | --- |
| `QUARKUS_DATASOURCE_JDBC_URL`, `..._USERNAME`, `..._PASSWORD` | povezava z bazo, obvezno zunaj razvoja |
| `QUARKUS_REST_CLIENT_GURS_URL` | naslov storitve WFS, privzeto `https://ipi.eprostor.gov.si` |

## Moduli

| Modul | Vsebina |
| --- | --- |
| `naslovi-api` | pogodba OpenAPI, viri REST, preslikava napak, zagon |
| `naslovi-services` | domena, pravila, transakcije, vmesniki DAO |
| `naslovi-persistence` | entitete, Panache, Liquibase, odjemalec GURS |

## Podatki

Geodetska uprava Republike Slovenije, Register naslovov, CC BY 4.0. Datum prenosa je pri vsakem uvozu (`GET /v1/uvozi`).
