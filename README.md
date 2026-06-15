<<<<<<< HEAD
# Brand2Parent (B2P)

A full-stack web application that helps retail investors discover the true corporate ownership behind products and brands they use every day.

Search for a product (e.g. **Melody**, **Instagram**, **Amul**), brand, or company name and instantly see ownership structure, investment availability, common mistakes, and stock information — visualized with an interactive ownership graph.

## Tech Stack

### Frontend
| Technology | Purpose |
|------------|---------|
| React 19 + TypeScript | UI framework |
| Vite | Build tool & dev server |
| Material UI (MUI) | Component library & theming |
| TanStack React Query | Server state & caching |
| React Flow (`@xyflow/react`) | Interactive ownership graph |
| Axios | HTTP client |

### Backend
| Technology | Purpose |
|------------|---------|
| Java 21 | Runtime |
| Spring Boot 3 | Application framework |
| Spring Web | REST API |
| Spring Security + JWT | Authentication |
| Spring Data JPA | Data access |
| H2 Database | Embedded persistence |
| MapStruct | DTO mapping |
| Lombok | Boilerplate reduction |
| SpringDoc OpenAPI | Swagger UI |

## Prerequisites

- **Java 21** (JDK)
- **Maven 3.9+**
- **Node.js 18+**

## Quick Start

### 1. Start the backend

```bash
cd backend
mvn spring-boot:run
```

API runs at **http://localhost:8080**
- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console

### 2. Start the frontend

**Option A — local Node in `venv/` (recommended if npm is not on PATH):**

```powershell
.\scripts\setup-node.ps1    # downloads Node + npm into venv/, installs deps
.\scripts\dev-frontend.ps1
```

**Option B — global Node.js:**

```bash
cd frontend
npm install
npm run dev
```

App runs at **http://localhost:5173**

### Troubleshooting

**H2 database locked** (`Database may be already in use`):

```powershell
.\scripts\stop-backend.ps1   # free port 8080
cd backend
mvn spring-boot:run
```

Only one backend instance should run at a time. The JDBC URL uses `AUTO_SERVER=TRUE` to reduce lock conflicts.

### Demo account

| Email | Password |
|-------|----------|
| demo@brand2parent.com | demo123 |

## API Endpoints

| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| GET | `/api/health` | No | Health check |
| GET | `/api/search?q=` | No | Search brands & companies |
| GET | `/api/brands/{slug}` | No | Brand detail + ownership graph |
| GET | `/api/companies/{slug}` | No | Company detail |
| GET | `/api/featured` | No | Curated examples |
| GET | `/api/stats` | No | Database statistics |
| POST | `/api/auth/register` | No | Create account |
| POST | `/api/auth/login` | No | Login (returns JWT) |

## Example Searches

| Search | Result |
|--------|--------|
| Melody | Owned by Parle Products (private) — not Parle Industries |
| Instagram | Owned by Meta Platforms — invest via META |
| Amul | Cooperative brand — not publicly listed |
| iPhone | Product of Apple Inc. — invest via AAPL |
| Maggi | Owned by Nestlé India — invest via NESTLEIND |

## Project Structure

```
B2P/
├── backend/                    # Spring Boot API
│   ├── pom.xml
│   └── src/main/java/com/b2p/
│       ├── config/             # Security, OpenAPI, data seeding
│       ├── controller/         # REST controllers
│       ├── dto/                # Data transfer objects
│       ├── entity/             # JPA entities
│       ├── mapper/             # MapStruct mappers
│       ├── repository/         # Spring Data repos
│       ├── security/           # JWT filter & provider
│       └── service/            # Business logic
└── frontend/                   # React TypeScript app
    └── src/
        ├── api/                # Axios clients
        ├── components/         # UI components + React Flow graph
        ├── context/            # Auth context
        ├── pages/              # Route pages
        └── types/              # TypeScript interfaces
```

## Disclaimer

This application is for **educational purposes only**. It does not provide financial advice. Always verify investment information independently before making decisions.
=======
# brand2parent
Helps in ticker clarification and reduces confusion 
>>>>>>> 63d35ff85a09c1689ad0ab7041fbc7c82c65e0c1
