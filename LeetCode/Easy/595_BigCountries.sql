-- Problem Link : https://leetcode.com/problems/big-countries/
-- Platform     : LeetCode
-- Difficulty   : Easy

# Write your MySQL query statement below
select name,population,area
FROM World
WHERE area>=3000000
OR
population>=25000000

