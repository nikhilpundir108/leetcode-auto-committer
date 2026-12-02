-- Problem: Replace Employee ID With The Unique Identifier (LeetCode #1378)
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 3462 ms (Beats 5.00%)
-- Memory: 0B (Beats 100.00%)
-- Solved At: 2026-11-28 01:00:21 IST
-- Link: https://leetcode.com/problems/replace-employee-id-with-the-unique-identifier/

# Write your MySQL query statement below
select eu.unique_id , e.name 
from employees e
left join employeeuni eu
on e.id=eu.id;