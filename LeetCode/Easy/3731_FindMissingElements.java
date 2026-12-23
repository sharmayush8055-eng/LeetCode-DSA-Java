/**
 * Problem Link : https://leetcode.com/problems/find-missing-elements/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        ArrayList<Integer>arr=new ArrayList<>();
        HashSet<Integer>hs=new HashSet<>();
        for(int ele:nums){
            hs.add(ele);
        }
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        for (int ele : nums) {
            low = Math.min(low, ele);
            high = Math.max(high, ele);
        }

        for(int i=low;i<=high;i++){
            if(!hs.contains(i)) arr.add(i);
        }
        return arr;
    }
}
