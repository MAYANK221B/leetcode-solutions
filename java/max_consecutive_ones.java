// ======================================
// LeetCode Problem: max consecutive ones
// Language: java
// Link: https://leetcode.com/problems/max-consecutive-ones/
// Synced by: LinkCode
// Date: 12/14/2026, 11:29:52 AM
// ======================================


class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max =0;
        int c =0;
        for(int i : nums){
            if(i==0){
                max = Math.max(c,max);
                c=0;
            }
            if(i==1)
                c++;
        }
        return Math.max(c,max);
    }
}