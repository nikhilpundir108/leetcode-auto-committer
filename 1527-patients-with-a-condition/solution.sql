-- Problem: Patients With a Condition (LeetCode #1527)
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 339 ms (Beats 94.24%)
-- Memory: 0B (Beats 100.00%)
-- Solved At: 2026-11-28 02:20:52 IST
-- Link: https://leetcode.com/problems/patients-with-a-condition/

# Write your MySQL query statement below
select patient_id, patient_name, conditions
from patients
where conditions like 'diab1%' or conditions like '% diab1%';