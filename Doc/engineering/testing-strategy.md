# Testing Strategy & Quality Assurance Plan
## Project: Smart Meal Planner & Nutrition Tracker

---

### 1. Test Levels

#### Unit Testing (Target: > 90% Line Coverage)
* Focus: Algorithmic computations, math validation, and string parsers.
* Core Suites:
  * **Mifflin-St Jeor math validation (F03)**: Parametric tests asserting BMR outputs across multi-demographics.
  * **Unit converter audit (F06)**: Validating dry/liquid weight conversions (e.g. converting tbsp to grams).
  * **String allergen parser (F07)**: Asserts exact match and fuzzy match filters correctly block targets (e.g. mapping "arachis oil" to PEANUTS allergy).

#### Integration Testing
* Focus: API gateway, middleware execution, database transactions, and cache sync.
* Core Suites:
  * **Safety Interceptor Middleware Test (F07)**: Intercept calendar event creations to verify hard blocks on allergens and soft warnings on sodium limit alerts.
  * **F10 Portal Consent Check**: Assert that request headers from coach session to client datasets reject with `HTTP 403` if user has revoked read access.
  * **Barcode Lookup Fallback**: Verify barcode queries fall back to secondary cached tables if the primary USDA external API times out.

#### End-to-End Visual & Functional Testing
* Focus: Complete user workflows under mobile/desktop screen constraints.
* Core Suites:
  * **Onboarding & Metric Setup Flow (F01 ➔ F03)**: Simulated onboarding automation from sign-up to macro dashboard configuration.
  * **Pantry-filtered Grocery Compile (F02 ➔ F06)**: Build calendar meals, update pantry inventory, generate shopping list, verify correct subtraction.

---

### 2. High-Priority Automated Test Cases

#### TC_001: Allergen Block validation
* **Pre-conditions**: User registered with `PEANUTS` allergen.
* **Action**: `POST /api/v1/calendar/event` with `recipe_id` containing "Peanut Butter Cupcakes".
* **Assert**: Response is `HTTP 403 Forbidden` containing safety payload:
  ```json
  {
    "code": "ALLERGEN_EXCLUSION_BLOCK",
    "message": "Recipe contains 'Peanut Butter' which conflicts with your registered PEANUT allergy."
  }
  ```
* **Verify**: No entry is created in the `calendar_events` table.

#### TC_002: Hypertension Sodium Threshold warning
* **Pre-conditions**: User registered with `HYPERTENSION` health condition.
* **Action**: `POST /api/v1/food/log` with 800mg of sodium.
* **Assert**: Response is `HTTP 200 OK` but includes alert metadata payload:
  ```json
  {
    "warning": "High Sodium Alert: Exceeds 50% of your daily clinical budget (2300mg)."
  }
  ```

---

### 3. CI/CD Pipeline Quality Gate Rules
1. **Security Scan**: Zero high or critical vulnerabilities allowed in dependencies (checked via `npm audit` or Snyk).
2. **Build Validation**: All linting rules (ESLint) must pass with 0 errors.
3. **Automated Coverage Gate**: Build will be aborted if unit test coverage falls below 85%.
