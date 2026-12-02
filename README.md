# PropTech

PropTech is a Java and Spring Boot application for managing real estate listings, property visits, and sales or rental transactions. The backend uses custom data structures to store records in memory, recommend listings, and track activity across geographic areas.

## Run locally

Install **JDK 17 or later**, then clone the repository:

```bash
git clone https://github.com/LauraDuarte720/propTech.git
cd propTech
```

Start the application with the included Maven Wrapper:

- **Windows (PowerShell):** `.\mvnw.cmd spring-boot:run`
- **macOS or Linux:** `./mvnw spring-boot:run`

Open [http://localhost:8080](http://localhost:8080). The app automatically loads sample listings, visits, and transactions from Armenia, Medellín, and Cali. It runs without a database server, and restarting restores the original demo data.

## Try the demo

| Role | Username | Demo password | What to try |
| --- | --- | --- | --- |
| Administrator | `admin` | `Admin123` | Open **Reportes** to see activity by city, price, visits, or closed transactions. |
| Agent | `carlos.mejia` | `Carlos123` | Open **Mis visitas** to see the visit queue and appointment history. |
| Client | `sofia.herrera` | `Sofia123A` | View **Recomendaciones** and **Favoritos**, then open **Explorar** to browse listings. |

These accounts are intended for the local demo.

## How the backend uses data structures

| Structure | Application |
| --- | --- |
| Hash tables | Look up records by ID, group listings by city, type, and status, and count visits. |
| AVL tree | Keep properties ordered by price and query a price range. |
| Priority queues | Order scheduled visits and rank alerts, properties, and potential clients. |
| Weighted graphs | Connect clients and properties through interactions and track transitions between geographic areas. |
| Stacks, queues, and lists | Keep property snapshots for undo, process support requests in arrival order, and store visit and transaction histories. |

Spring MVC controllers expose the REST API, services implement business rules, and repositories read and write the in-memory data. The browser interface is served by the same Spring Boot application.

## Tests

Run `.\mvnw.cmd test` on Windows or `./mvnw test` on macOS or Linux. The JUnit suite covers hash table collisions and resizing, priority ordering, graph operations, linear data structures, and commission calculations.
