# naslovi

Mikrostoritev projekta PRPO. Hrani lokalno kopijo Registra naslovov GURS za izbrane občine in pove, kateri naslovi in stanovanja so v pravokotniku na zemljevidu.

Lastnik: Gašper. Kliče jo storitev `obmocja`, sama kliče GURS samo ob uvozu.

> **Stanje (2. 1. 2027):** pripravljeni so ogrodje, CI in pogodba OpenAPI. Iskanje naslovov, baza, uvoz iz GURS in Docker so načrtovani in še niso narejeni.

## Zagon

Potrebuješ Javo 25. Pot do repozitorija naj bo brez presledkov, ker jih generator kode ne prenese.

```bash
./mvnw install -DskipTests
./mvnw quarkus:dev -pl :naslovi-api
```

Swagger UI je na <http://localhost:8081/q/swagger-ui>. Pokaže vse operacije iz pogodbe, klici pa še ne delujejo.

## Testi

```bash
./mvnw verify
```

## Moduli

| Modul | Vsebina |
| --- | --- |
| `naslovi-api` | pogodba OpenAPI, viri REST, preslikava napak, zagon |
| `naslovi-services` | domena, pravila, transakcije, vmesniki DAO |
| `naslovi-persistence` | entitete, Panache, Liquibase, odjemalec GURS |

## Podatki

Geodetska uprava Republike Slovenije, Register naslovov, CC BY 4.0.