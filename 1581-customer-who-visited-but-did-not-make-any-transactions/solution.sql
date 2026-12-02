-- Problem: Customer Who Visited but Did Not Make Any Transactions (LeetCode #1581)
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 1210 ms (Beats 89.72%)
-- Memory: 0B (Beats 100.00%)
-- Solved At: 2026-11-28 01:17:12 IST
-- Link: https://leetcode.com/problems/customer-who-visited-but-did-not-make-any-transactions/

select v.customer_id, count(*) as count_no_trans
from visits v
left join transactions t
on v.visit_id=t.visit_id
where t.transaction_id is null
group by v.customer_id;