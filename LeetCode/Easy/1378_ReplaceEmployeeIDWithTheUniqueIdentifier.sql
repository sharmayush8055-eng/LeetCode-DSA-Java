-- Problem Link : https://leetcode.com/problems/replace-employee-id-with-the-unique-identifier/
-- Platform     : LeetCode
-- Difficulty   : Easy

# Write your MySQL query statement below
SELECT eu.unique_id,e.name
FROM Employees as e
LEFT JOIN 
EmployeeUNI as eu
ON
e.id=eu.id

