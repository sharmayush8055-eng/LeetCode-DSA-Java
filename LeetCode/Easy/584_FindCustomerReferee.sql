-- Problem Link : https://leetcode.com/problems/find-customer-referee/
-- Platform     : LeetCode
-- Difficulty   : Easy

# Write your MySQL query statement below
SELECT name
FROM Customer
Where referee_id!=2
OR
referee_id IS NULL

