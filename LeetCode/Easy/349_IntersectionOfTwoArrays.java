/**
 * Problem Link : https://leetcode.com/problems/intersection-of-two-arrays/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums2.length;j++){
                if(nums1[i]==nums2[j]) {
                   set.add(nums2[j]);
                }
            }
        }
        int [] result=new int[set.size()];
        int idx=0;
        for(int num:set){
            result[idx++]=num;
        }
        return result;
    }
}
