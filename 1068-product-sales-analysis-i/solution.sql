-- Problem: Product Sales Analysis I (LeetCode #1068)
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 1049 ms (Beats 98.54%)
-- Memory: 0B (Beats 100.00%)
-- Solved At: 2026-11-28 01:06:02 IST
-- Link: https://leetcode.com/problems/product-sales-analysis-i/

# Write your MySQL query statement below
select p.product_name, s.year, s.price
from sales s
left join product p
on p.product_id=s.product_id;