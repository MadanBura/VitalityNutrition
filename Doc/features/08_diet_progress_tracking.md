# Feature Specification: F08 — Diet Goal & Progress Tracking

---

### 1. Purpose & Scope
Provide a dashboard view detailing the user's historical trends for body weight, daily caloric intake, macronutrient distributions, water intake, and specific target goal compliance percentages.

---

### 2. Inputs & Parameters
* `userId` (UUID): Logged-in user.
* `metricType` (Enum): `WEIGHT`, `CALORIES`, `MACROS`, `WATER`, `ALL`.
* `range` (Enum): `7_DAYS`, `30_DAYS`, `90_DAYS`, `YEAR`.

---

### 3. Outputs & Results
* Success: Aggregated historical datasets for charting.
* Trend analysis (e.g., Average daily deficit, weight rate of change).

---

### 4. API Responsibilities
* **`GET /api/v1/analytics/trends?metric=CALORIES&range=30_DAYS`**: Get calorie trend data.
* **`POST /api/v1/analytics/weight-log`**: Log daily weight.
* **Payload Response (Calorie trends)**:
  ```json
  {
    "metric": "CALORIES",
    "range": "30_DAYS",
    "averageIntakeKcal": 2040,
    "targetBudgetKcal": 2150,
    "datapoints": [
      { "date": "2026-06-01", "consumed": 2100, "target": 2150 },
      { "date": "2026-06-02", "consumed": 1950, "target": 2150 }
    ]
  }
  ```

---

### 5. Integration Boundaries
* **Nutrition Tracking (F05)**: Sources daily food logging data.
* **Water Tracking (F09)**: Sources hydration levels.
* **Coach Portal (F10)**: Feeds trend data to client review panel for coaches.

---

### 6. Error & Failure Scenarios
* **Missing Historic Records**: New users who have logged zero records. Response: returns empty data arrays with placeholder instructions to begin logging.
* **Extraneous Weight Variance**: Input weight changes by > 10% in a single day (e.g., typo logging 800kg instead of 80kg). Prompt warning modal: *"Are you sure you entered your weight correctly?"*
