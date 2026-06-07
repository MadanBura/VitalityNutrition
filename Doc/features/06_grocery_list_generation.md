# Feature Specification: F06 — Smart Grocery List Generator

---

### 1. Purpose & Scope
Automatically compile and aggregate ingredients from weekly planned meal schedules into a consolidated shopping list. The system categorizes items by grocery section, standardizes weights/volumes, and excludes items currently flagged as "in stock" in the user's pantry.

---

### 2. Inputs & Parameters
* `userId` (UUID): Logged-in user's identifier.
* `startDate` (Date): Start range.
* `endDate` (Date): End range.
* `excludePantryItems` (Boolean): Toggle to subtract owned inventory items.

---

### 3. Outputs & Results
* Consolidate array of items:
  * Name of item.
  * Required quantity (with scaling conversions, e.g. converting teaspoons + cups into grams/ounces).
  * Category (e.g., Produce, Meat, Baking, Dairy).
  * Checked/Purchased status.

---

### 4. API Responsibilities
* **`GET /api/v1/grocery-list?startDate=2026-06-05&endDate=2026-06-12`**: Fetch compiled list.
* **`PATCH /api/v1/grocery-list/item/{itemId}`**: Toggle checklist state (purchased vs. needed).
* **`POST /api/v1/grocery-list/custom`**: Manually append custom items to list (e.g., "paper towels").
* **Payload Response**:
  ```json
  {
    "dateRange": "2026-06-05 to 2026-06-12",
    "categories": {
      "Produce": [
        { "name": "Avocado", "amount": 3, "unit": "units", "purchased": false },
        { "name": "Spinach", "amount": 250, "unit": "grams", "purchased": false }
      ],
      "Dairy": [
        { "name": "Greek Yogurt", "amount": 500, "unit": "grams", "purchased": true }
      ]
    }
  }
  ```

---

### 5. Integration Boundaries
* **Calendar Planner (F02)**: Reads scheduled recipes to find active ingredients.
* **Pantry Inventory Manager**: Check list against user inventory database to subtract in-stock foods.

---

### 6. Error & Failure Scenarios
* **Empty Calendar Exception**: No meals scheduled in the requested range. Returns `HTTP 200 OK` with message `"No meals scheduled for this period. Try planning some meals first."`
* **Unit Parsing Failure**: Combining "3 leaves" of basil with "1 cup" of basil. System defaults to listing them as separate line items rather than losing data, logging a metric fallback.
