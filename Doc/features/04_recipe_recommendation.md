# Feature Specification: F04 — Personalized Recipe Recommendation Engine

---

### 1. Purpose & Scope
Generate health-safe, customized recipe suggestions based on user profiles (dietary preference, health conditions, allergens) and historical eating habits. Recommends meal options that align with caloric budgets and macronutrient balance.

---

### 2. Inputs & Parameters
* `userId` (UUID): Identifier of target user.
* `mealType` (Enum): `BREAKFAST`, `LUNCH`, `DINNER`, `SNACK`.
* `limit` (Integer): Number of suggestions requested (default `5`).
* `pantryIngredients` (Array of Strings, Optional): Ingredients currently available.
* `maxPrepTime` (Integer, Optional): Maximum prep + cook duration in minutes.

---

### 3. Outputs & Results
* Array of matching recipe objects containing:
  * Recipe name, image, preparation steps.
  * Prep time, cook time, difficulty.
  * Full nutritional breakdown (calories, fat, protein, carbs, sugar, sodium).
  * Match index (e.g., % match based on user pantry inventory).

---

### 4. API Responsibilities
* **`GET /api/v1/recipes/recommendations?mealType=BREAKFAST`**: Get recommended recipes.
* **Payload Response**:
  ```json
  {
    "recommendations": [
      {
        "recipeId": "e2bb368c-dfa2-4a0b-9df0-7c70311f9f25",
        "title": "Avocado Toast with Egg",
        "prepTimeMinutes": 10,
        "cookTimeMinutes": 5,
        "calories": 310,
        "macros": { "protein": 12, "fat": 18, "carbs": 24 },
        "matchPercentage": 92
      }
    ]
  }
  ```

---

### 5. Integration Boundaries
* **Food Database (F05)**: Sources basic ingredient profiles.
* **Allergen Alert (F07)**: Pre-filters search indexes before matching recipes.
* **User Profile (F01)**: Provides target dietary parameters.

---

### 6. Error & Failure Scenarios
* **Zero Results State**: High restrictions (e.g., Celiac + Vegan + Nut Allergy + CKD) yield empty results. Fallback: Query simple single-ingredient dishes (e.g., steamed brown rice, baked sweet potato) and log a warning to adjust preferences.
* **Search Engine Latency**: If search query exceeds 1 second, fallback to cached static, generic allergen-free recipe blocks based on preference.
