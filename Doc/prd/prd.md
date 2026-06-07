# Product Requirements Document (PRD)
## Project: Smart Meal Planner & Nutrition Tracker

---

### 1. Introduction
The Smart Meal Planner & Nutrition Tracker is a web and mobile-based application designed to empower individuals to take control of their dietary health. The product maps dietary science with modern UI design to simplify daily meal tracking and custom recipe discovery, with a high emphasis on medical and allergen safety.

---

### 2. User Roles
* **Standard User (Self-managed)**: Log meals, configure diets, generate grocery lists.
* **Clinical User (Managed)**: Standard user who has linked their account to an external Dietitian or Coach.
* **Dietitian / Coach**: Accesses client dashboards, reviews nutrient trends, and curates customized meal plans.
* **System Administrator**: Manages food databases, resolves user support requests, and monitors system health.

---

### 3. Detailed User Flows

#### Flow 1: Onboarding and Metric Registration
```mermaid
graph TD
    A[Start Onboarding] --> B[Enter Demographics & Activity Level]
    B --> C[Select Dietary Preference & Allergies]
    C --> D[Identify Medical Conditions]
    D --> E[Establish Target Goals: Weight Loss/Gain]
    E --> F[Calculate BMR/TDEE & Compute Macros]
    F --> G[Initialize Dashboard & First Meal Plan]
```

#### Flow 2: Recipe Recommendations & Logging
```mermaid
graph TD
    A[Access Recommendations Screen] --> B[System filters out Allergens & Medical Flags]
    B --> C[Analyze Pantry Inventory & Preferences]
    C --> D[Generate 5 Recommended Recipes]
    D --> E[User selects recipe & adds to Calendar]
    E --> F[Generate aggregate daily nutrition stats]
```

---

### 4. Detailed Feature Requirements

#### F01: User Profile & Health Metric Registration
* **Input**: Height, weight, age, biological sex, activity level (sedentary, moderate, active), medical conditions (Type-2 Diabetes, Hypertension, Celiac), dietary preferences, allergens.
* **System Action**: Multi-step registration form validation. Standardize input format, hash credentials, and securely encrypt demographic and health fields.

#### F02: Meal Planning Calendar
* **Input**: User clicks day/time slot, chooses meal type (Breakfast, Lunch, Dinner, Snack), selects items, specifies serving multiplier.
* **System Action**: Updates weekly plan table, adjusts expected nutritional totals, synchronizes changes to DB.

#### F03: Calorie & Macro Calculator
* **Input**: Current weight, goal weight, target rate of change (e.g., 0.5 kg/week).
* **System Action**: Calculates BMR via Mifflin-St Jeor, adjusts with physical activity multiplier. Sets macronutrient splits: Protein (1.2–2.0g/kg body weight), Fats (20–35% of total energy), Carbohydrates (remainder).

#### F04: Personalized Recipe Recommendation Engine
* **Input**: Preference matrix, available ingredients, calendar slot.
* **System Action**: Query verified recipes using vector search. Apply strict exclusion filter for allergens and safety alerts. Return top recommendations sorted by relevance.

#### F05: Nutrition Tracking & Food Database
* **Input**: Search query or barcode scan.
* **System Action**: Query food DB (e.g., USDA FoodData Central integration + local verified database). Return matched foods with full nutritional breakdown. Allow user to input custom gram amounts and log to diary.

#### F06: Smart Grocery List Generator
* **Input**: Date range for meal plans, toggle for pantry inventory exclusions.
* **System Action**: Extract ingredients from all meal events in the date range. Deduplicate identical ingredients, convert units (e.g., ounces to grams), categorize by store aisle (e.g., Produce, Dairy), and generate output list.

#### F07: Health Condition & Allergen Alert System
* **Input**: Meal logged or planned recipe.
* **System Action**: Intercept logging request. Run strict check. If recipe contains allergens, block action and present high-priority warnings. If sodium or sugar content exceeds 50% of the user's daily limit (based on Hypertension/Diabetes profiles), display informational safety warnings.

#### F08: Diet Goal & Progress Tracking
* **Input**: Historical dates, selected metric (weight, calories, water, macros).
* **System Action**: Extract database logs for the user. Format datasets and return charts (line charts for weight, bar charts for calorie/macro budgets).

#### F09: Water Intake Tracker
* **Input**: Log action (+250ml, +500ml, custom amount).
* **System Action**: Update water log. Render dynamic hydration glass graphic. Send push notification reminder if no input received within 3 hours during awake windows.

#### F10: Dietitian & Coach Portal Integration
* **Input**: Client search, authorization token.
* **System Action**: Allow coach to view client logs in read-only mode, or edit mode if client has granted full collaborative write permission. Allow coach to post notes and push customized recipes directly onto the client's calendar.

---

### 5. Out of Scope
* Direct integration with smart appliances (e.g., smart refrigerators).
* Automated food delivery (e.g., integration with Instacart or UberEats for direct buying; list generation only).
* Medical diagnostics or prescribing pharmaceuticals.

---

### 6. Non-Functional Requirements
* **Scalability**: Support up to 100,000 active concurrent users.
* **Latency**: Barcode scans must resolve under 400ms.
* **Compliance**: Complete alignment with HIPAA guidelines for Dietitian/Coach communications.
