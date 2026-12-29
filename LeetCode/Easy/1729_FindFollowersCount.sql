-- Problem Link : https://leetcode.com/problems/find-followers-count/
-- Platform     : LeetCode
-- Difficulty   : Easy


SELECT 
    user_id,
    COUNT(follower_id) AS followers_count
FROM Followers
GROUP BY user_id
ORDER BY user_id;

