# [0182. Duplicate Emails](https://leetcode.com/problems/duplicate-emails/)

## Difficulty: `Easy` | Topics: `Database`

---

## 📝 Problem Statement

Table: `Person`

```
+-------------+---------+
| Column Name | Type    |
+-------------+---------+
| id          | int     |
| email       | varchar |
+-------------+---------+
id is the primary key (column with unique values) for this table.
Each row of this table contains an email. The emails will not contain uppercase letters.
```

 

Write a solution to report all the duplicate emails. Note that it's guaranteed that the email field is not NULL.

Return the result table in **any order**.

The result format is in the following example.

 

**Example 1:**

```
Input: 
Person table:
+----+---------+
| id | email   |
+----+---------+
| 1  | a@b.com |
| 2  | c@d.com |
| 3  | a@b.com |
+----+---------+
Output: 
+---------+
| Email   |
+---------+
| a@b.com |
+---------+
Explanation: a@b.com is repeated two times.
```

---

## 📈 Submission Details

- **Language:** MySQL
- **Runtime:** 445 ms (Beats 46.97%)
- **Memory:** 0B (Beats 100.00%)
- **Submission Date:** 2026-12-02 11:35:37 IST
- **LeetCode Link:** [View Problem](https://leetcode.com/problems/duplicate-emails/)
