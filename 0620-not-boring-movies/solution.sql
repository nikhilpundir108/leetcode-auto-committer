-- Problem: Not Boring Movies (LeetCode #620)
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 261 ms (Beats 81.00%)
-- Memory: 0B (Beats 100.00%)
-- Solved At: 2026-11-28 19:54:51 IST
-- Link: https://leetcode.com/problems/not-boring-movies/

# Write your MySQL query statement below
select id, movie, description, rating
from cinema
where mod(id,2)=1 and description not like 'boring'
order by rating desc;