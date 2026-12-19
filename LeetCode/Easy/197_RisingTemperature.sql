-- Problem Link : https://leetcode.com/problems/rising-temperature/
-- Platform     : LeetCode
-- Difficulty   : Easy

SELECT today.id
FROM Weather AS today
WHERE EXISTS (
    SELECT 1
    FROM Weather AS yesterday
    WHERE yesterday.temperature < today.temperature
    AND DATEDIFF(today.recordDate, yesterday.recordDate) = 1
);
