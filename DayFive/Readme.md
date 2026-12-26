# Day 5 - Java Programming Practice (Capgemini Training) [26-12-26]

This folder contains my Day 5 Java programming practice completed as part of the Capgemini Training Program. The exercises focus on mastering 2D arrays, matrix manipulations, traversal algorithms, pattern generation, and array optimization techniques through practical problem-solving scenarios.

---

## Problems Covered

### 1. Spiral Clockwise Matrix Traversal
**File:** `Spiral_Traversal.java`

Developed a program to traverse a 4×4 matrix in clockwise spiral order by continuously shrinking the top, bottom, left, and right boundaries until every element is visited.

**Concepts Used**
- 2D Arrays
- Boundary-Shrinking Traversal
- Spiral Matrix Algorithm
- Loop Control

---

### 2. 90-Degree Clockwise Matrix Rotation
**File:** `Ninety_Degree_Rotation.java`

Implemented a 90° clockwise matrix rotation on a 4×4 grid by iterating column-by-column from the bottom row up to the top row to output the rotated layout.

**Concepts Used**
- 2D Arrays
- Index Mapping & Matrix Rotation
- Nested Loops
- Matrix Output Formatting

---

### 3. Terrain Map Saddle-Point Lookout Spotter
**File:** `Saddle_Point_LookOut.java`

Built a program to identify the saddle point of a matrix by finding the maximum value in each column and using a helper method to check whether it is simultaneously the minimum value in its row.

**Concepts Used**
- 2D Arrays
- Row & Column Searching
- Helper Methods
- Conditional Logic

---

### 4. Pascal's Triangle Rows Builder
**File:** `Pascal_Traingle.java`

Generated a user-specified number of rows of Pascal's Triangle using `ArrayList`, where each interior element is computed as the sum of the two adjacent elements from the previous row.

**Concepts Used**
- `ArrayList` (Collections Framework)
- Dynamic Row Construction
- Nested Loops
- User Input (`Scanner`)

---

### 5. Daily Profit Best Unbroken Streak Total
**File:** `Best_Profit_Streak.java`

Implemented a Kadane's Algorithm approach to find the maximum sum obtainable from any contiguous subarray of daily profits, representing the strongest uninterrupted profit streak.

**Concepts Used**
- 1D Arrays
- Kadane's Algorithm
- Dynamic Programming
- Subarray Optimization

---

### 6. Grid Row-Zero Cleaner (Without Chain Reaction)
**File:** `Grid_Row_Zero_Cleaner.java`

Developed a program to update a matrix so that whenever an element is `0`, its entire row and column are set to `0`, using `HashSet` tracking in a two-pass approach to prevent cascading modifications.

**Concepts Used**
- 2D Arrays
- `HashSet` Tracking
- Two-Pass Matrix Algorithm
- Row & Column Operations

---

### 7. Stock Price Single Buy-Then-Sell Best Profit
**File:** `Buy_Sell_Stock.java`

Implemented a single-pass greedy algorithm to compute the maximum profit from one stock buy-and-sell transaction by tracking the lowest price seen so far and updating the best possible profit.

**Concepts Used**
- 1D Arrays
- Greedy Algorithm
- Minimum Value Tracking
- Single-Pass Optimization

---

### 8. Longest Consecutive Sequence Spotter
**File:** `Longest_Common_Sequence.java`

Built a program that sorts an unsorted integer array and scans through adjacent elements to determine the length of the longest consecutive number sequence.

**Concepts Used**
- 1D Arrays
- Array Sorting (`Arrays.sort`)
- Sequence Traversal (`while` Loops)
- Consecutive Run Detection

---

### 9. Hollow Diamond Star Pattern Generator
**File:** `Hollow_Diamond.java`

Implemented a console pattern generator that takes the half-height from user input and prints a symmetrical hollow diamond made of `*` characters by dynamically adjusting leading and inner spaces across the upper and lower halves.

**Concepts Used**
- Nested Loops (`for`, `while`)
- Dynamic Spacing & Symmetry Logic
- Pattern Printing
- User Input (`Scanner`)
