# Requirements Traceability Matrix (RTM)
## Project: Smart Meal Planner & Nutrition Tracker

---

### 1. Bidirectional Traceability Mapping

| BRD Requirement ID | PRD Section ID | Feature ID | Schema Entity (Table/Fields) | Associated KPI | Associated Test Case |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **BRD_01**: Demographic & Health Setup | PRD_4.1 (Onboarding Setup) | **F01**: User Profile & Health Metrics | `users`, `user_profiles` | User Account Creation Vol. | TC_001 (Setup Profile) |
| **BRD_02**: Meal Calendar Planner | PRD_4.2 (Calendar Management) | **F02**: Meal Planning Calendar | `calendar_events` | Weekly Calendar Retention | TC_003 (Add Meal to Calendar) |
| **BRD_03**: Calorie & Macro Target Math | PRD_4.3 (Nutrition Targets) | **F03**: Calorie & Macro Calculator | `calorie_targets` | Goal Target Adherence % | TC_004 (BMR Formula Validation) |
| **BRD_04**: Recipe Recommendations | PRD_4.4 (Recipe Suggestions) | **F04**: Recipe Recommendation Engine | `recipes` | Recommendation Click Rate | TC_005 (Fetch Recommendations) |
| **BRD_05**: Nutrition Log Database | PRD_4.5 (Food Tracker) | **F05**: Nutrition Tracking & Database | `food_items`, `food_logs` | Search P95 Latency SLA | TC_006 (Search & Log Item) |
| **BRD_06**: Consolidated Grocery List | PRD_4.6 (Shopping Compiler) | **F06**: Smart Grocery List Generator | Reads `calendar_events`, `recipes` | Weekly List Compiles | TC_007 (Generate Shopping List) |
| **BRD_07**: Clinical Allergen Warning | PRD_4.7 (Safety Interceptor) | **F07**: Health Condition & Allergen Alerts | Read `user_profiles.allergens` | Accidental Exposure Rate | TC_001 (Allergen Block), TC_002 (Sodium Warning) |
| **BRD_08**: Progress Visualizations | PRD_4.8 (Analytics Dashboard) | **F08**: Diet Goal & Progress Tracking | Reads `food_logs`, `weight_logs` | Weekly Progress Views | TC_008 (Render Progress Charts) |
| **BRD_09**: Fluid Hydration Tracking | PRD_4.9 (Water Logging) | **F09**: Water Intake Tracker | `water_logs` | Average Daily Fluid (ml) | TC_009 (Water Reminder Trigger) |
| **BRD_10**: Collaborative Dietitian Portal| PRD_4.10 (Coach Operations) | **F10**: Dietitian & Coach Portal | `dietitian_links` | Active Shared Dashboards | TC_010 (Consent Revoke Block) |

---

### 2. Validation Audit Summary
* **BRD Coverage**: 100% (6 key business guidelines successfully expanded into 10 core functional feature mappings).
* **Entity Mapping**: All schema tables directly link to at least one feature trace path.
* **Verification Scope**: Every feature trace path resolves to a corresponding integration or unit test case under `Doc/engineering/testing-strategy.md`.
