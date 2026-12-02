-- Problem: Group Sold Products By The Date (LeetCode #1484)
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 559 ms (Beats 38.93%)
-- Memory: 0B (Beats 100.00%)
-- Solved At: 2026-11-28 02:50:13 IST
-- Link: https://leetcode.com/problems/group-sold-products-by-the-date/

# Write your MySQL query statement below
select sell_date, count(distinct product) as num_sold, group_concat( distinct product order by product ) as products
from activities
group by sell_date
order by sell_date;
