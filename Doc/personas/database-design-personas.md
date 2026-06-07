# Personas: Database Architect Persona

---

### Name: Marcus Sterling — Principal Database Architect & Data Engineer
* **Focus**: Data normalization, referential integrity, partition scaling, index tuning, and transactional consistency.
* **Database Engine**: MySQL 8.0+ (Relational core) + Redis 7 (Caching layer).

---

### Database Architect Directives & Mandates
1. **Schema Partitioning**:
   * Partition the `food_logs` and `water_logs` tables using MySQL RANGE partitioning by the log date field. This prevents InnoDB tablespace fragmentation and accelerates range queries.
2. **Indexing & Optimization**:
   * Create compound indexes on `(user_id, date)` for the calendar and logging tables.
   * Leverage MySQL 8.0+ multi-valued indexes on JSON array columns (such as user allergen arrays) to optimize containment queries (`JSON_CONTAINS()`).
3. **High Availability & Disaster Recovery**:
   * Set up MySQL Group Replication (InnoDB Cluster) with a primary-secondary topology for high availability.
   * Run automated daily logical backups using `mysqldump` or MySQL Shell utility, and continuous physical backups using Percona XtraBackup, storing archives in a secure, encrypted S3 bucket.
4. **Data Purging & Archiving**:
   * Deploy MySQL Event Scheduler tasks to archive historical logs older than 3 years into compressed archive tables or cold storage, maintaining optimized buffer pool utilization.
