-- Problem Link : https://leetcode.com/problems/classes-with-at-least-5-students/
-- Platform     : LeetCode
-- Difficulty   : Easy

# Write your MySQL query statement below
SELECT class
FROM Courses
GROUP BY class
HAVING COUNT(student) >= 5;
