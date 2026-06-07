# Database Schema Design
## Project: Smart Meal Planner & Nutrition Tracker

---

### 1. Entity Relationship Design (DDL)

```sql
-- Enable UUID extension
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- F01: User Profile Table
CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    email VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE user_profiles (
    user_id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
    date_of_birth DATE NOT NULL,
    biological_sex VARCHAR(10) NOT NULL CHECK (biological_sex IN ('MALE', 'FEMALE')),
    height_cm DECIMAL(5, 2) NOT NULL CHECK (height_cm > 0),
    weight_kg DECIMAL(5, 2) NOT NULL CHECK (weight_kg > 0),
    activity_level VARCHAR(30) NOT NULL CHECK (activity_level IN ('SEDENTARY', 'LIGHTLY_ACTIVE', 'MODERATELY_ACTIVE', 'VERY_ACTIVE')),
    dietary_preference VARCHAR(30) DEFAULT 'NONE',
    allergens VARCHAR(50)[] DEFAULT '{}',
    health_conditions VARCHAR(50)[] DEFAULT '{}',
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- F03: Calorie Targets Table
CREATE TABLE calorie_targets (
    user_id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
    daily_calories INT NOT NULL CHECK (daily_calories >= 1200),
    protein_g INT NOT NULL,
    fat_g INT NOT NULL,
    carbs_g INT NOT NULL,
    sodium_mg_limit INT DEFAULT 2300,
    sugar_g_limit INT DEFAULT 40,
    calculated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- F05: Foods Database
CREATE TABLE food_items (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    barcode VARCHAR(50) UNIQUE,
    name VARCHAR(255) NOT NULL,
    brand VARCHAR(100),
    calories_per_100g INT NOT NULL CHECK (calories_per_100g >= 0),
    protein_per_100g DECIMAL(5, 2) NOT NULL,
    fat_per_100g DECIMAL(5, 2) NOT NULL,
    carbs_per_100g DECIMAL(5, 2) NOT NULL,
    sodium_per_100g INT NOT NULL DEFAULT 0,
    sugar_per_100g DECIMAL(5, 2) NOT NULL DEFAULT 0,
    allergens_present VARCHAR(50)[] DEFAULT '{}',
    is_verified BOOLEAN DEFAULT FALSE
);

-- F04: Recipes Database
CREATE TABLE recipes (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    title VARCHAR(255) NOT NULL,
    description TEXT,
    prep_time_minutes INT NOT NULL,
    cook_time_minutes INT NOT NULL,
    servings INT NOT NULL DEFAULT 1,
    calories INT NOT NULL,
    protein_g INT NOT NULL,
    fat_g INT NOT NULL,
    carbs_g INT NOT NULL,
    sodium_mg INT NOT NULL,
    sugar_g INT NOT NULL,
    allergens_contained VARCHAR(50)[] DEFAULT '{}',
    instructions TEXT[] NOT NULL
);

-- F02: Meal Planning Calendar Events
CREATE TABLE calendar_events (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    plan_date DATE NOT NULL,
    meal_type VARCHAR(20) NOT NULL CHECK (meal_type IN ('BREAKFAST', 'LUNCH', 'DINNER', 'SNACK')),
    recipe_id UUID REFERENCES recipes(id) ON DELETE SET NULL,
    food_item_id UUID REFERENCES food_items(id) ON DELETE SET NULL,
    servings DECIMAL(4, 2) NOT NULL DEFAULT 1.0,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_event_source CHECK (recipe_id IS NOT NULL OR food_item_id IS NOT NULL)
);

-- F05: Nutrition Logging Diary
CREATE TABLE food_logs (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    log_date DATE NOT NULL,
    meal_type VARCHAR(20) NOT NULL CHECK (meal_type IN ('BREAKFAST', 'LUNCH', 'DINNER', 'SNACK')),
    food_item_id UUID REFERENCES food_items(id) ON DELETE SET NULL,
    grams DECIMAL(6, 2) NOT NULL CHECK (grams > 0),
    logged_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- F09: Hydration Logs
CREATE TABLE water_logs (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    log_date DATE NOT NULL,
    volume_ml INT NOT NULL CHECK (volume_ml > 0),
    logged_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- F10: Coach Portal Linkage Table
CREATE TABLE dietitian_links (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    coach_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    client_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    consent_scope VARCHAR(30) NOT NULL CHECK (consent_scope IN ('READ_ONLY', 'COLLABORATIVE_WRITE', 'REVOKED')),
    linked_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (coach_id, client_id)
);
```

---

### 2. Indexes and Performance Optimization
* `CREATE INDEX idx_calendar_user_date ON calendar_events (user_id, plan_date);` -> Optimizes calendar calendar rendering.
* `CREATE INDEX idx_food_logs_user_date ON food_logs (user_id, log_date);` -> Accelerates progress logging dashboards.
* `CREATE INDEX idx_food_barcode ON food_items (barcode) WHERE barcode IS NOT NULL;` -> Instant barcode scan lookup target (50ms SLA).
* `CREATE INDEX idx_user_allergens ON user_profiles USING GIN (allergens);` -> Optimized GIN index to speed up safety filtering.
