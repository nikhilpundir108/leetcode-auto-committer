# [0197. Rising Temperature](https://leetcode.com/problems/rising-temperature/)

## Difficulty: `Easy` | Topics: `Database`

---

## 📝 Problem Statement

Table: `Weather`

```
+---------------+---------+
| Column Name   | Type    |
+---------------+---------+
| id            | int     |
| recordDate    | date    |
| temperature   | int     |
+---------------+---------+
id is the column with unique values for this table.
There are no different rows with the same recordDate.
This table contains information about the temperature on a certain day.
```

 

Write a solution to find all dates' `id` with higher temperatures compared to its previous calendar dates (yesterday).

Return the result table in **any order**.

The result format is in the following example.

 

**Example 1:**

```
Input: 
Weather table:
+----+------------+-------------+
| id | recordDate | temperature |
+----+------------+-------------+
| 1  | 2015-01-01 | 10          |
| 2  | 2015-01-02 | 25          |
| 3  | 2015-01-03 | 20          |
| 4  | 2015-01-04 | 30          |
+----+------------+-------------+
Output: 
+----+
| id |
+----+
| 2  |
| 4  |
+----+
Explanation: 
In 2015-01-02, the temperature was higher than the previous day (10 -> 25).
In 2015-01-04, the temperature was higher than the previous day (20 -> 30).
```

---

## 📈 Submission Details

- **Language:** MySQL
- **Runtime:** 465 ms (Beats 75.53%)
- **Memory:** 0B (Beats 100.00%)
- **Submission Date:** 2026-11-28 01:26:38 IST
- **LeetCode Link:** [View Problem](https://leetcode.com/problems/rising-temperature/)
