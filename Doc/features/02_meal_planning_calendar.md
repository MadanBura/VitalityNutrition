# Feature Specification: F02 — Meal Planning Calendar

---

### 1. Purpose & Scope
Provide a grid-based calendar view where users can plan daily or weekly meals. It supports scheduling specific food items or recipes, scaling portions, copying days, and reviewing the cumulative caloric/macronutrient projection for any chosen day.

---

### 2. Inputs & Parameters
* `userId` (UUID): Logged-in user's identifier.
* `date` (Date): Target planning date.
* `mealType` (Enum): `BREAKFAST`, `LUNCH`, `DINNER`, `SNACK`.
* `recipeId` (UUID, Optional): ID of the planned recipe.
* `foodItemId` (UUID, Optional): ID of a raw/logged database item.
* `servings` (Decimal): Scaling multiplier (default `1.0`).

---

### 3. Outputs & Results
* Success: `HTTP 200 OK` returning scheduled meal array for the specified date range.
* Cumulative nutrition totals (computed dynamically based on recipe profiles).
* Error: `HTTP 400 Bad Request` or allergen blocks.

---

### 4. API Responsibilities
* **`GET /api/v1/calendar?startDate=YYYY-MM-DD&endDate=YYYY-MM-DD`**: Retrieve meal items.
* **`POST /api/v1/calendar/event`**: Schedule a recipe or item to a calendar slot.
* **`DELETE /api/v1/calendar/event/{eventId}`**: Remove a scheduled item.
* **`POST /api/v1/calendar/copy-day`**: Copy meals from `sourceDate` to `targetDate`.
* **Payload Structure (Event addition)**:
  ```json
  {
    "date": "2026-06-05",
    "mealType": "LUNCH",
    "recipeId": "e2bb368c-dfa2-4a0b-9df0-7c70311f9f25",
    "servings": 1.5
  }
  ```

---

### 5. Integration Boundaries
* **Personalized Recipes (F04)**: Feeds chosen recipes into the planner.
* **Allergen Alert (F07)**: Checks recipes for conflicts before adding event.
* **Grocery List (F06)**: Reads planned recipes to compile aggregated ingredients.

---

### 6. Error & Failure Scenarios
* **Allergen Violation**: User attempts to schedule a meal containing an active allergen. Request is rejected with `HTTP 403 Forbidden` and warning payload.
* **Out-of-Range Date**: Attempting to plan meals more than 1 year in the future. Response: `HTTP 400 Bad Request` with message `"Plan date exceeds scheduling limit."`
* **Concurrency Lock**: Two sessions modifying the same plan date. Handled via pessimistic database locking.
* **Null ID**: Creating an event without specifying a recipe or custom food item. Returns `HTTP 400 Bad Request`.
