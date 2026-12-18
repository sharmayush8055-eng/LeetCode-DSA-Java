/**
 * Problem Link : https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists/
 * Platform     : LeetCode
 * Difficulty   : Hard
 */

class triplet{
    int val;
    int row;
    int col;
    triplet(int val,int row,int col){
        this.val=val;
        this.row=row;
        this.col=col;
    }

}
class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
PriorityQueue<triplet> pq = new PriorityQueue<>(
    (a, b) -> Integer.compare(a.val, b.val)
);
    int max=Integer.MIN_VALUE;
    for(int i=0;i<nums.size();i++){
        int val=nums.get(i).get(0);
        pq.add(new triplet(val,i,0));
        max=Math.max(max,val);
    }
    int start = 0;
    int end = Integer.MAX_VALUE;
    while(pq.size()==nums.size()){
    triplet curr=pq.remove();
    int min=curr.val;
    if(max-min < end-start ||
   (max-min == end-start && min < start)){
    start=min;
    end=max;
   }
    int row = curr.row;
    int nextCol =curr.col + 1;

    if(nextCol >= nums.get(row).size()) {
        break;
    }
    int nextVal=nums.get(row).get(nextCol);
    pq.add(new triplet(nextVal, row, nextCol));

    max=Math.max(max,nextVal);
    }
    return new int[]{start,end};
}
}

