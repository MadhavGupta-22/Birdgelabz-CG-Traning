# Day 4 - Java Programming Practice (Capgemini Training) [22-12-26]

This folder contains my Day 4 Java programming practice completed as part of the Capgemini Training Program. The exercises focus on time arithmetic with day rollover, conditional scoring, and priority-based classification using Java.

---

## Problems Covered

### 1. Train Arrival 24-Hour Time Addition With Day Wrap
**File:** `Train_Arrival_24_Hour_Time_Addition_With_Day_Wrap.java`

Implemented a 24-hour arrival time calculator that converts departure time and travel duration into total minutes, computes elapsed days, and wraps the resulting arrival time cleanly into 24-hour `HH MM` format.

**Concepts Used**
- Time Unit Conversion (Hours ↔ Minutes)
- Modulo (`%`) & Integer Division (`/`)
- 24-Hour Clock & Day Wrap-Around
- User Input (`Scanner`)

---

### 2. Parcel Delivery Priority Lane Score Assigner
**File:** `Parcel_Delivery_Priority_Lane_Score_Assigner.java`

Built a parcel priority scoring system that adds weighted points for fragile (+40), perishable (+50), express (+30), and long-distance (`>= 200`, +20) shipments, then assigns `Tier-1 Urgent`, `Tier-2 Fast`, or `Tier-3 Standard`.

**Concepts Used**
- Boolean Attribute Evaluation
- Weighted Score Accumulation
- Threshold-Based Tier Classification
- Conditional Statements (`if-else`)
