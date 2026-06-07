# KPI Framework
## Project: Smart Meal Planner & Nutrition Tracker
**Version**: 2.0  
**Review Cadence**: Weekly (Engineering SLAs) | Monthly (Business & Clinical) | Quarterly (Strategic)  
**Owner**: Product Lead  
**Last Updated**: 2026-06-06

---

> **How to read this document**  
> Each metric includes: definition · target · measurement method · alert threshold · owner.  
> 🔴 = Blocker (halt release / trigger incident) · 🟡 = Warning (review in sprint) · 🟢 = Healthy

---

## 1. Business & Engagement Metrics

| Metric | Definition | Target | Alert Threshold | Owner | Cadence |
|--------|-----------|--------|-----------------|-------|---------|
| **MAU / DAU** | Unique users active per day vs. per month | DAU/MAU > 0.40 | 🟡 < 0.30 · 🔴 < 0.20 | Product | Weekly |
| **Meal Plan Retention (W4)** | % of users scheduling ≥ 3 meal-plan days (F02) week-over-week at week 4 | > 60% | 🟡 < 50% · 🔴 < 35% | Product | Weekly |
| **Onboarding Completion Rate** | % of new sign-ups completing the full profile setup (dietary goals, allergens, calorie budget) | > 75% | 🟡 < 60% · 🔴 < 45% | Product | Weekly |
| **Coaching Link Conversion** | % of MAU who link accounts to a certified professional (F10) | > 15% | 🟡 < 10% | Growth | Monthly |
| **Feature Adoption Rate** | % of MAU using ≥ 3 core features (meal planner, tracker, barcode scan) per week | > 40% | 🟡 < 25% | Product | Monthly |
| **7-Day Churn Rate** | % of new users who do not return after day 1 within 7 days | < 30% | 🟡 > 40% · 🔴 > 55% | Product | Weekly |

---

## 2. Clinical & Safety Metrics
> ⚠️ **Healthcare-Critical Section** — Any 🔴 metric triggers an immediate incident response, system audit, and must be reviewed by the clinical advisor before the next deployment.

| Metric | Definition | Target | Alert Threshold | Owner | Cadence |
|--------|-----------|--------|-----------------|-------|---------|
| **Accidental Allergen Exposure Rate** | Any event where a restricted allergen is logged or recommended to a user with an active allergen restriction | **0%** | 🔴 Any single event = P0 incident | Safety Lead | Real-time |
| **Allergen Detection False Negative Rate** | % of allergen-containing meals that the Safety Interceptor (F07) fails to flag | **0%** | 🔴 Any single event = P0 incident | Engineering | Weekly audit |
| **Allergen Detection False Positive Rate** | % of safe meals incorrectly flagged as allergen-containing | < 2% | 🟡 > 5% · 🔴 > 10% | Engineering | Weekly |
| **Dietary Goal Adherence** | % of users maintaining calorie and macro logs within ±10% of their calculator budget (F03) | > 50% weekly compliance | 🟡 < 35% | Clinical | Monthly |
| **Sodium Threshold Alert Resolution Rate** | % of triggered soft-alerts (F07) where user replaces high-sodium recipe with a recommended alternative | > 45% | 🟡 < 30% | Product/Clinical | Monthly |
| **Clinician Data Accuracy Report Rate** | % of linked coaches (F10) who flag a data discrepancy in a patient's log per month | < 2% | 🟡 > 5% · 🔴 > 10% | Clinical | Monthly |

---

## 3. Product Quality & Reliability Metrics

| Metric | Definition | Target | Alert Threshold | Owner | Cadence |
|--------|-----------|--------|-----------------|-------|---------|
| **App Crash-Free Session Rate** | % of app sessions that complete without a crash | > 99.5% | 🟡 < 99% · 🔴 < 98% | Engineering | Daily |
| **API Error Rate (5xx)** | % of total API calls returning server-side errors | < 0.1% | 🟡 > 0.5% · 🔴 > 1% | Engineering | Real-time |
| **User-Reported Bug Rate** | Number of in-app bug reports per 1,000 MAU per month | < 5 / 1k MAU | 🟡 > 10 · 🔴 > 20 | Engineering | Monthly |
| **App Store Rating** | Average rating on iOS App Store & Google Play | ≥ 4.3 stars | 🟡 < 4.0 · 🔴 < 3.5 | Product | Monthly |
| **Push Notification Opt-In Rate** | % of users who allow push notifications (meal reminders, alerts) | > 55% | 🟡 < 40% | Product | Monthly |

---

## 4. Data Quality Metrics
> Nutrition apps live or die on food database accuracy. These metrics are non-negotiable for clinical credibility.

| Metric | Definition | Target | Alert Threshold | Owner | Cadence |
|--------|-----------|--------|-----------------|-------|---------|
| **Food DB Entry Accuracy Rate** | % of food entries verified against an authoritative source (USDA, manufacturer label) | > 98% | 🟡 < 95% · 🔴 < 90% | Data | Monthly |
| **UPC Barcode Scan Success Rate** | % of barcode inputs resolving to verified entries on first lookup | > 90% | 🟡 < 80% · 🔴 < 70% | Engineering | Weekly |
| **User Food Correction Rate** | % of logged meals where user manually edits auto-populated nutrition data | < 5% | 🟡 > 10% (signals DB quality issue) | Data | Monthly |
| **Duplicate Food Entry Rate** | % of new food entries added to DB that are duplicates of existing entries | < 1% | 🟡 > 3% | Data | Monthly |

---

## 5. Engineering & Performance Metrics (SLAs)

| Metric | Definition | Target | Alert Threshold | Owner | Cadence |
|--------|-----------|--------|-----------------|-------|---------|
| **Search Query P95 Latency** | 95th percentile response time for recipe/food search queries (F05) | < 300ms | 🟡 > 500ms · 🔴 > 1s | Engineering | Real-time |
| **Search Query P99 Latency** | 99th percentile response time for recipe/food search queries (F05) | < 700ms | 🔴 > 1.5s | Engineering | Real-time |
| **Safety Interceptor Latency (F07)** | Synchronous execution time of allergen/nutrition audit middleware on meal add | < 50ms (p99) | 🟡 > 75ms · 🔴 > 150ms | Engineering | Real-time |
| **System Availability** | Cumulative uptime across all services | 99.95% quarterly | 🔴 < 99.9% | Engineering | Real-time |
| **RTO (Recovery Time Objective)** | Maximum acceptable time to restore service after an outage | < 30 minutes | 🔴 > 1 hour | Engineering | Per incident |
| **RPO (Recovery Point Objective)** | Maximum acceptable data loss window in case of failure | < 15 minutes | 🔴 > 1 hour | Engineering | Per incident |
| **CI/CD Deployment Success Rate** | % of deployments that complete without rollback | > 95% | 🟡 < 90% · 🔴 < 80% | Engineering | Per deploy |
| **Mean Time to Detect (MTTD)** | Average time from incident start to alert firing | < 5 minutes | 🟡 > 10 min · 🔴 > 30 min | Engineering | Per incident |
| **Mean Time to Resolve (MTTR)** | Average time from alert to full service restoration | < 2 hours | 🟡 > 4 hrs · 🔴 > 8 hrs | Engineering | Per incident |

---

## 6. Financial & Growth Metrics (If Monetized)
> Adapt or remove this section for fully free-tier applications. Even for free apps, infra cost-per-user should be tracked.

| Metric | Definition | Target | Owner | Cadence |
|--------|-----------|--------|-------|---------|
| **Monthly Recurring Revenue (MRR)** | Total recurring subscription revenue per month | Per business plan | Finance | Monthly |
| **Premium Conversion Rate** | % of free users converting to a paid plan | > 8% | Growth | Monthly |
| **Customer Acquisition Cost (CAC)** | Total marketing spend ÷ new paid users | < $12 | Finance | Monthly |
| **Average Revenue Per User (ARPU)** | MRR ÷ total paying users | Per business plan | Finance | Monthly |
| **Infrastructure Cost per MAU** | Total cloud/infra cost ÷ MAU | < $0.50 / MAU | Engineering | Monthly |

---

## 7. Incident Response Protocol

| Severity | Trigger | Response Time | Action |
|----------|---------|--------------|--------|
| **P0 — Critical** | Any allergen exposure event; availability < 99% over 1 hour | < 15 min | Page on-call engineer + clinical advisor; halt new deployments |
| **P1 — High** | Crash-free rate < 98%; API error rate > 1%; Safety Interceptor > 150ms | < 1 hour | Engineering team review; hotfix within 4 hours |
| **P2 — Medium** | Any 🟡 warning threshold breached for 2+ consecutive days | < 24 hours | Added to next sprint backlog |
| **P3 — Low** | Any metric trending toward 🟡 threshold | Next sprint | Logged and monitored |

---

## Appendix: Feature Reference Index

| Code | Feature |
|------|---------|
| F02 | Meal Calendar Planner |
| F03 | Calorie & Macro Budget Calculator |
| F05 | Recipe & Food Search Database |
| F07 | Safety Interceptor (Allergen + Sodium Middleware) |
| F10 | Certified Nutritionist / Coach Account Linking |