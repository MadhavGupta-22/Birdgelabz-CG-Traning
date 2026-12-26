
# Day 3 – Java Programming Practice

This folder contains solutions to **Problems 9–13** from the BridgeLabz/Capgemini Java training series. The exercises focus on strengthening decision-making, bitwise operations, arithmetic calculations, progressive billing, and greedy algorithms through practical real-world scenarios.

## Topics Covered

### 9. Smart Thermostat Seasonal Energy Mode Selector
- Applied conditional statements to determine the appropriate thermostat operating mode based on season and room temperature.
- Implemented multiple temperature ranges for Summer and Winter while displaying the recommended target temperature.

### 10. Combined Access Rights Checker (View, Edit, Delete)
- Used bitwise operators to decode numeric permission flags.
- Verified View, Edit, and Delete access independently using bitwise AND (`&`) operations.
# Day 3 - Java Programming Practice (Capgemini Training) [21-12-26]

This folder contains my Day 3 Java programming practice completed as part of the Capgemini Training Program. The exercises focus on decision-making, bitwise operations, academic grading logic, progressive billing, and greedy algorithms through real-world scenarios.

---

## Problems Covered

### 1. Smart Thermostat Seasonal Energy Mode Selector
**File:** `Smart_Thermostat_Seasonal_Energy_Mode_Selector.java`

Built a seasonal thermostat controller that selects the operating mode (`High Cool`, `Eco Cool`, `High Heat`, `Eco Heat`, or `Fan Only`) and displays the recommended target temperature based on season (`S`/`W`) and room temperature.

**Concepts Used**
- Nested `if-else` Statements
- Character Normalization (`Character.toUpperCase`)
- Range-Based Classification
- Input Validation

---

### 2. Combined Access Rights Checker (View, Edit, Delete)
**File:** `Combined_Access_Rights_Checker.java`

Implemented a permission decoder that uses bitwise AND (`&`) operations on a numeric access code to independently verify View, Edit, and Delete access rights.

**Concepts Used**
- Bitwise AND Operator (`&`)
- Ternary Operator (`? :`)
- Bitmask Flag Decoding
- User Input (`Scanner`)

---

### 3. University Ending Score & Honors Standing Converter
**File:** `University_Ending_Score_Honors_Standing_Converter.java`

Developed a grading program that computes the average percentage and 10-point score across three subjects, then assigns the final academic standing (`First Division with Distinction`, `First Division`, `Pass`, or `Fail`) using subject-wise minimum thresholds.

**Concepts Used**
- Floating-Point Arithmetic
- Compound Conditional Checks (`&&`, `||`)
- Formatted Output (`System.out.printf`)
- Academic Standing Rules

---

### 4. Water Supply Meter Tiered Commercial Bill
**File:** `Water_Supply_Meter_Tiered_Commercial_Bill.java`

Implemented a progressive slab-based billing system for commercial water usage that applies a conservation rebate for low usage (`< 15` units) and a 12% high-consumption levy for excessive usage (`> 60` units).

**Concepts Used**
- Progressive Tiered Pricing
- Conditional Rebates & Levies
- `if-else` Branching
- Arithmetic Calculations

---

### 5. Exact Change Coin & Note Minimum Breakdown
**File:** `Exact_Change_Coin_Note_Minimum_Breakdown.java`

Built a change calculator that computes the exact balance owed from a payment and uses a greedy approach to break it down into the minimum number of Indian currency notes and coins (₹500 down to ₹1).

**Concepts Used**
- Greedy Algorithm
- Integer Division (`/`) & Modulo (`%`)
- Currency Denomination Breakdown
- Conditional Control Flow
### 11. University Ending Score & Honors Standing Converter
- Calculated percentage and converted it to a 10-point academic score.
- Determined the final academic standing based on subject-wise minimum requirements and distinction criteria.

### 12. Water Supply Meter Tiered Commercial Bill
- Implemented progressive slab-based billing for commercial water consumption.
- Applied conservation rebates for low usage and high-consumption levies for excessive usage.

### 13. Exact Change Coin & Note Minimum Breakdown
- Calculated the exact change owed from a payment.
- Used the greedy algorithm to determine the minimum number of Indian currency notes and coins required for the change.

