-- Problem: Fix Names in a Table (LeetCode #1667)
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 544 ms (Beats 97.62%)
-- Memory: 0B (Beats 100.00%)
-- Solved At: 2026-11-28 02:12:37 IST
-- Link: https://leetcode.com/problems/fix-names-in-a-table/

# Write your MySQL query statement below
select user_id, concat(upper(substring(name,1,1)),lower(substring(name,2))) as name 
from users
order by user_id;
