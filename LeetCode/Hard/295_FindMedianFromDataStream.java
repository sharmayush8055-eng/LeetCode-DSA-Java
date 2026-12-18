/**
 * Problem Link : https://leetcode.com/problems/find-median-from-data-stream/
 * Platform     : LeetCode
 * Difficulty   : Hard
 */

class MedianFinder {
        PriorityQueue<Integer>pqMax=new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer>pqMin=new PriorityQueue<>();  
    public MedianFinder() {
    
    }
    
    public void addNum(int num) {
        if(pqMax.size()==0) pqMax.add(num);
        else {
            if(num<pqMax.peek()) pqMax.add(num);
            else pqMin.add(num);
        }
        if(pqMax.size()==pqMin.size()+2){
            pqMin.add(pqMax.remove());
        }
        if(pqMin.size()==pqMax.size()+2){
            pqMax.add(pqMin.remove());
        }
    }
    
    public double findMedian() {
        if(pqMin.size()==pqMax.size()+1) return pqMin.peek();
        else if(pqMin.size()+1==pqMax.size()) return pqMax.peek();
        else return (pqMin.peek()+pqMax.peek())/2.0;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */
