/**
 * Problem Link : https://leetcode.com/problems/k-diff-pairs-in-an-array/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int findPairs(int[] nums, int k) {
     HashMap<Integer,Integer>map=new HashMap<>();
      for(int ele:nums){
        if(map.containsKey(ele)){
        int freq=map.get(ele);
        map.put(ele,freq+1);
      }  
      else map.put(ele,1);
    }

      int count=0;
      if(k<0) return 0;
      if(k==0){
        for(int freq:map.values()){
            if(freq>=2) count++;
        }
      }
      else{
      for(int ele:map.keySet()){
        if(map.containsKey(ele+k)) count++;
       }
      }
      return count;
    }
}
