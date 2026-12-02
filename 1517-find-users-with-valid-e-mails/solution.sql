-- Problem: Find Users With Valid E-Mails (LeetCode #1517)
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 735 ms (Beats 83.81%)
-- Memory: 0B (Beats 100.00%)
-- Solved At: 2026-11-28 02:31:39 IST
-- Link: https://leetcode.com/problems/find-users-with-valid-e-mails/

SELECT user_id, name, mail
FROM Users
WHERE REGEXP_LIKE(
    mail,
    '^[a-zA-Z][a-zA-Z0-9_.-]*@leetcode[.]com$',
    'c'
);