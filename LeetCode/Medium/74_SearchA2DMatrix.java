/**
 * Problem Link : https://leetcode.com/problems/search-a-2d-matrix/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length;
        int n=matrix[0].length;
        int  start=0;
        int end=n*m-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            int row=mid/n;
            int col=mid%n;
             int value=matrix[row][col];
            if(value==target) return true;
            else if(value<target) start=mid+1;
            else end=mid-1;
        }
        return false;
    }
}
