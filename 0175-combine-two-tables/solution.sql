-- Problem: Combine Two Tables (LeetCode #175)
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 330 ms (Beats 97.52%)
-- Memory: 0B (Beats 100.00%)
-- Solved At: 2026-11-28 02:02:27 IST
-- Link: https://leetcode.com/problems/combine-two-tables/

select p.firstname, p.lastname, a.city, a.state
from person p
left join address a
on p.personid=a.personid;