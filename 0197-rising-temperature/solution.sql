-- Problem: Rising Temperature (LeetCode #197)
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 465 ms (Beats 75.53%)
-- Memory: 0B (Beats 100.00%)
-- Solved At: 2026-11-28 01:26:38 IST
-- Link: https://leetcode.com/problems/rising-temperature/

# Write your MySQL query statement below
select w.id
from weather w
join weather we
on datediff(w.recorddate,we.recorddate)=1
where w.temperature>we.temperature;