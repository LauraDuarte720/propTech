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

## Main features

| Workflow | What the system does |
| --- | --- |
| Listing management | Administrators publish listings, assign agents, and track changes to property details and prices. The action history lets them undo eligible changes. |
| Property discovery | Clients browse listings by city, property type, price, and other criteria. They can save favorites and see recommendations based on their preferences and previous interactions. |
| Visits and support | Agents can confirm, reschedule, cancel, or attend visits and handle client support requests. The system checks scheduling conflicts and keeps a history of appointments. |
| Sales and rentals | Agents track transactions from creation to closure. Closing a sale or rental updates the property's status, and its commission counts toward the agent's total earnings. |
| Reports and alerts | Administrators can compare visits, price ranges, and closings. Alert rules flag patterns such as repeated visits without a closing, frequent price changes, or an overloaded agent. |
| Geographic analysis | The system tracks how client interest moves between areas and summarizes patterns at the city and zone levels. Agents can also identify potential clients for their assigned listings. |

## Team contributions

**Laura Duarte** built Java services and REST endpoints for managing listings, agents, visits, and transactions. She implemented custom collections, including the AVL tree used to find properties within a price range. Her alert rules flag high-demand listings, and her reports show where visits and closings occur. She also led the integration of the role-specific dashboards with the API.

**Joab Suárez** built the Java domain model and in-memory repositories. He implemented the rules that keep listings consistent with transactions: closing a sale marks the property as sold, and closing a rental marks it as rented. He also built the administrative action history, using snapshots to restore earlier property details and checking for later visits or transactions before allowing an undo.

Two workflows illustrate how their contributions fit together:

- **Recommendations and geographic analysis.** Laura implemented the graph and the first recommendation algorithm, which uses weighted client interactions to rank listings. Joab extended this work to find similar properties, identify potential clients for agents, and track how interest shifts between geographic areas.
- **Visit scheduling.** Laura implemented visit registration, VIP scheduling, and the agent's visit queue interface. Joab added rules for confirming, rescheduling, cancelling, and completing visits, and connected those actions to the agent's calendar.

## Architecture

PropTech runs as one Spring Boot application. It serves the browser pages and exposes the REST endpoints they call. Spring MVC controllers handle HTTP requests, services apply the business rules, and repositories access the domain objects and indexes held in memory. Mappers translate between domain objects and the data transfer objects (DTOs) returned as JSON.

### Frontend and backend responsibilities

| Browser interface · HTML, CSS, and JavaScript | Backend · Java and Spring Boot |
| --- | --- |
| Collects login details, keeps the returned user in browser session storage, and opens the dashboard for that role. | Checks credentials against the configured administrator and the agent and client records, then returns the user's role. |
| Displays listing cards, search filters, calendars, forms, reports, and alerts. Sends user actions to the API and displays the results. | Manages listing and visit state, validates changes, records transactions, calculates commissions, and generates reports and alerts. |
| Displays ranked recommendations and provides an optional chat assistant on the property exploration page. | Scores and ranks available properties using client preferences and weighted interactions. |

The frontend was developed with assistance from **Claude Sonnet 5.1**. The optional chat assistant calls Groq from the browser. The listing recommendations are computed by the Java backend.

### Directory tree

```text
propTech/
├── pom.xml                         Maven dependencies and build configuration
├── mvnw, mvnw.cmd                  Maven launchers for Unix and Windows
├── .mvn/wrapper/                   Maven Wrapper configuration
└── src/
    ├── main/
    │   ├── java/co/edu/uniquindio/com/proptech/
    │   │   ├── ProptechApplication.java
    │   │   ├── config/             Startup demo data (DataLoader.java)
    │   │   ├── controllers/        HTTP endpoints
    │   │   ├── domain/             model/, dtos/, enums/
    │   │   ├── exceptions/         Domain errors and HTTP error handling
    │   │   ├── mappers/            Conversions between domain objects and DTOs
    │   │   ├── repositories/       Repository interfaces and in-memory implementations
    │   │   ├── services/           Business rules, analytics, and recommendations
    │   │   ├── structures/         Custom collections, trees, and graphs
    │   │   └── utils/              Alert scheduling and commission calculations
    │   └── resources/
    │       ├── application.properties
    │       └── static/             Login, role dashboards, and shared JavaScript
    └── test/java/co/edu/uniquindio/com/proptech/
        ├── structures/             Collection and graph tests
        └── utils/                  Commission calculator tests
```

## How the backend uses data structures

| Structure | Application |
| --- | --- |
| Hash tables | Look up records by ID, group listings by city, type, and status, and count visits. |
| AVL tree | Keep properties ordered by price and query a price range. |
| Priority queues | Order scheduled visits and rank alerts, properties, and potential clients. |
| Weighted graphs | Connect clients and properties through interactions and track transitions between geographic areas. |
| Stacks, queues, and lists | Keep property snapshots for undo, process support requests in arrival order, and store visit and transaction histories. |

### Follow a recommendation through the code

1. When Sofia opens her dashboard, the [client page](src/main/resources/static/client_dashboard.html) requests `GET /recommendations/client/{clientId}` using her demo account ID.
2. The [recommendation service](src/main/java/co/edu/uniquindio/com/proptech/services/RecommendationService.java) scores available listings against her budget, areas of interest, preferred property type, and minimum bedroom count. It adds weights from her past interactions and a bonus based on clients with similar activity.
3. The [controller](src/main/java/co/edu/uniquindio/com/proptech/controllers/RecommendationController.java) maps the ranked properties to DTOs. The dashboard displays them under **Recomendaciones** in the order returned by the API.

## Tests

Run `.\mvnw.cmd test` on Windows or `./mvnw test` on macOS or Linux. The JUnit suite covers hash table collisions and resizing, priority ordering, graph operations, linear data structures, and commission calculations.
