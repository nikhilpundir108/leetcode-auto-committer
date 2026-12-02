-- Problem: Employees Earning More Than Their Managers (LeetCode #181)
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 420 ms (Beats 60.03%)
-- Memory: 0B (Beats 100.00%)
-- Solved At: 2026-12-02 11:27:54 IST
-- Link: https://leetcode.com/problems/employees-earning-more-than-their-managers/

select e.name as Employee
from employee e
join employee m
on e.managerId=m.id
where e.salary>m.salary;

