-- Problem: Duplicate Emails (LeetCode #182)
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 445 ms (Beats 46.97%)
-- Memory: 0B (Beats 100.00%)
-- Solved At: 2026-12-02 11:35:37 IST
-- Link: https://leetcode.com/problems/duplicate-emails/

select email as Email
from person
group by email
having count(email)>1;