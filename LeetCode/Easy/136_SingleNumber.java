/**
 * Problem Link : https://leetcode.com/problems/single-number/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int singleNumber(int[] nums) {
        int xor=0;
        for(int ele:nums){
            xor=xor^ele;
        }
        return xor;
    }
}
