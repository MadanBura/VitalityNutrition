# Feature Specification: F05 — Nutrition Tracking & Food Database

---

### 1. Purpose & Scope
Log consumed foods against a verified food database containing ingredient breakdowns. The feature supports keyword auto-complete search, custom food entry, and barcode lookup to quickly identify nutrition profiles.

---

### 2. Inputs & Parameters
* `query` (String): Free text search input.
* `barcode` (String): UPC/EAN scan input.
* `logDate` (Date): Targeted day for logging.
* `quantity` (Decimal): Measurement unit quantity (e.g., `150`).
* `unit` (Enum): `GRAMS`, `OUNCES`, `SERVING`, `ML`.

---

### 3. Outputs & Results
* Success: List of matched foods (for query search) or single matched item (for barcode lookup).
* User Daily Log updated, recalculating current totals against budget targets.

---

### 4. API Responsibilities
* **`GET /api/v1/food/search?query=oats`**: Returns matching ingredients from DB.
* **`GET /api/v1/food/barcode/{upcCode}`**: Scan parser.
* **`POST /api/v1/food/log`**: Add food event to log.
* **`GET /api/v1/food/log?date=YYYY-MM-DD`**: Get food events for daily diary.
* **Payload Structure (Food Logging)**:
  ```json
  {
    "date": "2026-06-05",
    "mealType": "BREAKFAST",
    "foodItemId": "75c32810-74e2-41ba-bd29-c027878d655f",
    "grams": 80
  }
  ```

---

### 5. Integration Boundaries
* **External Databases**: Syncs with USDA FoodData Central and GS1 barcode registry.
* **Health & Allergen Alert (F07)**: Triggers validation intercept before updating daily diary.
* **Diet Goal & Progress (F08)**: Feeds tracking graphs with historical aggregates.

---

### 6. Error & Failure Scenarios
* **Food Not Found (Barcode)**: Barcode is not found in database. Response: `HTTP 404 Not Found` with prompt to "Create Custom Food Item".
* **USDA API Rate Limit**: Fallback to local cached database.
* **Incorrect Weight Inputs**: Gram count > 10,000 in a single entry rejected with error message `"Single log size exceeds safety parameter limit."`
