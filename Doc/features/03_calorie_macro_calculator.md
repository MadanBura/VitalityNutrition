# Feature Specification: F03 — Calorie & Macro Calculator

---

### 1. Purpose & Scope
Automatically determine nutritional energy thresholds (TDEE, BMR) and macronutrient distribution ratios (proteins, fats, carbs) custom-tailored to the user's goals and health profiles.

---

### 2. Calculations & Equations

#### Basal Metabolic Rate (BMR) - Mifflin-St Jeor
* **Men**: $BMR = 10 \times \text{weight (kg)} + 6.25 \times \text{height (cm)} - 5 \times \text{age (y)} + 5$
* **Women**: $BMR = 10 \times \text{weight (kg)} + 6.25 \times \text{height (cm)} - 5 \times \text{age (y)} - 161$

#### Total Daily Energy Expenditure (TDEE)
* $TDEE = BMR \times \text{Activity Multiplier}$
  * `SEDENTARY`: 1.2
  * `LIGHTLY_ACTIVE`: 1.375
  * `MODERATELY_ACTIVE`: 1.55
  * `VERY_ACTIVE`: 1.725

#### Daily Calorie Budget Target
* **Lose Weight**: $TDEE - 500 \text{ kcal}$ (capped at a minimum floor of 1200 kcal/day for safety).
* **Gain Weight**: $TDEE + 300 \text{ kcal}$.
* **Maintain**: $TDEE$.

---

### 3. Inputs & Parameters
* Profile metrics (Age, Sex, Weight, Height, Activity Level).
* Goal: `LOSE_WEIGHT`, `GAIN_WEIGHT`, `MAINTAIN_WEIGHT`.
* Target velocity (e.g., 0.25 kg/week, 0.5 kg/week).

---

### 4. Outputs & Results
* Daily Calorie Budget (kcal).
* Carbohydrate Target (grams & %).
* Protein Target (grams & %).
* Fat Target (grams & %).
* Sodium/Sugar thresholds (derived from health conditions like Hypertension/Diabetes).

---

### 5. API Responsibilities
* **`POST /api/v1/nutrition/calculate`**: Endpoint triggered during onboarding or profile changes to calculate targets.
* **`GET /api/v1/nutrition/budget`**: Retrieve active user targets.
* **Payload Response**:
  ```json
  {
    "dailyCalorieTarget": 2150,
    "macros": {
      "protein": { "grams": 140, "calories": 560, "percentage": 26 },
      "fat": { "grams": 72, "calories": 648, "percentage": 30 },
      "carbs": { "grams": 235, "calories": 940, "percentage": 44 }
    },
    "healthLimits": {
      "maxSodiumMg": 2300,
      "maxSugarG": 40
    }
  }
  ```

---

### 6. Error & Failure Scenarios
* **Age/Demographics Out of Bounds**: Age < 13 or > 120. Response: `HTTP 400 Bad Request` with message `"Age parameters must be between 13 and 120."`
* **Deficit Threshold Violation**: Calculated budget drops below safety boundary (e.g., 1000 kcal). System overrides and locks budget to 1200 kcal, logging a safety warning to the user dashboard.
