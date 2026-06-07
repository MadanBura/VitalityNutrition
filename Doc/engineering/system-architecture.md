# System Architecture Document
## Project: Smart Meal Planner & Nutrition Tracker

---

### 1. High-Level Component Architecture

```mermaid
graph TD
    Client[Web/Mobile Client] -->|HTTPS / WSS| GW[API Gateway / Auth Broker]
    GW -->|Route Requests| Auth[Identity & Consent Service]
    GW -->|Route Requests| Calc[Calorie Target Service - F03]
    GW -->|Route Requests| Meal[Meal Planning Calendar Service - F02]
    GW -->|Route Requests| Search[Food Search & Scan Service - F05]
    GW -->|Route Requests| Rec[Recipe Recommendation Service - F04]
    GW -->|Route Requests| Portal[Dietitian Coach Portal - F10]
    
    %% Middleware intercept
    Meal -.->|Verify Ingredients| Safety[Safety Interceptor & Alert Engine - F07]
    Safety -.->|Read Allergy Profile| Auth
    
    %% Databases
    Auth -->|Read/Write| DB[(Relational DB - PostgreSQL)]
    Calc -->|Read Targets| DB
    Meal -->|Save Calendar| DB
    Search -->|Query Cache| Cache[(In-Memory Cache - Redis)]
    Search -->|Query Foods| DB
    Search -->|Fetch Barcodes| Ext[External GS1 / USDA API]
    Rec -->|Vector Lookup| VDB[(Vector DB - Elasticsearch / PgVector)]
    Portal -->|Audit Logs| DB
```

---

### 2. Technology Stack Decoupling
* **Frontend**: Next.js (App Router), TypeScript, TailwindCSS, Chart.js for data visualization.
* **Backend Services**: Node.js/TypeScript microservices using Express, containerized via Docker.
* **Primary Relational Store**: PostgreSQL (manages users, calendar events, hydration, and logs).
* **Caching & Queue Layer**: Redis (caches search queries, GS1 barcode data, active session states).
* **Search / Recommendation Engine**: PostgreSQL with `pgvector` extension for semantic search and fast preference/allergen matching.
* **Infrastructure**: AWS (ECS Fargate for container hosting, RDS for database, ElastiCache for Redis).

---

### 3. Security, Compliance & Data Isolation
* **HIPAA Boundaries**:
  * All communications containing Personal Health Information (PHI) must be encrypted in transit using TLS 1.3.
  * DB fields for height, weight, medical conditions, and demographic details are encrypted at rest using AES-256 (KMS-managed keys).
  * Auditing triggers log every write, view, or change action by clinical professionals on behalf of clients.
* **Network Isolation**: Backend microservices and database engines reside in private subnets behind an Application Load Balancer (ALB) and public-facing NAT Gateways.
