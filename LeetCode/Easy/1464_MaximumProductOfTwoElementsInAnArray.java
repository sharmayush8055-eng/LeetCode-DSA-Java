/**
 * Problem Link : https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int maxProduct(int[] nums) {
     PriorityQueue<Integer>pq=new PriorityQueue<>(Collections.reverseOrder()) ;
     for(int num:nums){
        pq.add(num);
     }
     int i=pq.poll();
     int j=pq.poll();
    return (i-1)*(j-1);
    
    }
}
