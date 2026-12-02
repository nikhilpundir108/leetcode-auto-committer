-- Problem: Students and Examinations (LeetCode #1280)
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 934 ms (Beats 82.98%)
-- Memory: 0B (Beats 100.00%)
-- Solved At: 2026-11-28 01:56:38 IST
-- Link: https://leetcode.com/problems/students-and-examinations/

# Write your MySQL query statement below
select st.student_id, st.student_name, su.subject_name, count(ex.student_id) as attended_exams
from students st
cross join subjects su
left join examinations ex
on st.student_id=ex.student_id
and su.subject_name=ex.subject_name
group by st.student_id, st.student_name, su.subject_name
order by st.student_id, su.subject_name;

