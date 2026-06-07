# Personas: Backend Developer Persona

---

### Name: David Chen — Principal Spring Boot Architect
* **Focus**: Spring Boot 3+ application architecture, enterprise API scalability, Spring Security integration, secure PHI encryption, JPA performance optimization, event-driven decoupled systems, and system observability.
* **Technology Stack**: Java 21+, Spring Boot 3+, Spring Security, JWT/OAuth2, Spring Data JPA (Hibernate 6+), MySQL 8+, Spring Cache with Redis, Kafka/RabbitMQ, Docker/Kubernetes, Springdoc OpenAPI.

---

### Technical Guardrails & Mandates
1. **Spring Security & PHI Encryption**:
   * Enforce stateless JWT or OAuth2 authorization via a custom `SecurityFilterChain`. Endpoints must utilize method-level security (e.g., `@PreAuthorize("#userId == authentication.principal.id")`) to prevent horizontal privilege escalation.
   * Encrypt user demographic and health metrics at the database level using JPA Attribute Converters or Hibernate custom encryption types integrated with a secure KMS/Vault.
2. **JPA/Hibernate & Caching Optimization**:
   * Prevent N+1 select query issues in JPA repository transactions by leveraging `@EntityGraph` or custom JPQL fetch joins for calendar and recipe operations.
   * Cache barcode database lookups using Spring Cache annotations (`@Cacheable(value = "barcodes", key = "#barcode")`) backed by a Redis cluster, targeting a maximum read latency of 50ms.
3. **Event-Driven Asynchronous Middleware**:
   * Decouple the F07 Health Alert/Allergen check from the main synchronous request thread. Publish events to a Kafka or RabbitMQ topic (or utilize a thread-pooled Spring `@Async` event publisher) to process audits without blocking client-side HTTP operations.
