-- Problem: Employee Bonus (LeetCode #577)
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 1030 ms (Beats 69.48%)
-- Memory: 0B (Beats 100.00%)
-- Solved At: 2026-11-28 01:44:46 IST
-- Link: https://leetcode.com/problems/employee-bonus/

# Write your MySQL query statement below
select e.name , b.bonus
from employee e
left join bonus b
on e.empid=b.empid
where b.bonus<1000
or b.bonus is null;
