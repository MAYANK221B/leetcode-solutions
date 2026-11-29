// ======================================
// LeetCode Problem: two sum
// Language: java
// Link: https://leetcode.com/problems/two-sum/
// Synced by: LinkCode
// Date: 11/29/2026, 1:41:56 AM
// ======================================


class Solution {
    public int[] twoSum(int[] nums, int target) {

// *********************Brute Force Solution****************************** 
//         int l = nums.length;
//         int a=0;
//         int b;
//         int f =0;
//         int[] res = new int[2];
//         for(int i=0;i<l-1;i++){
//             for(int j=i+1;j<l;j++){
//                 if(nums[j]==target-nums[i]){
//                 res[0]= i;
//                 res[1] = j;
//                 f=1;
//                 break;
//             }
//             }
//             if(f==1)
//             break;
//         }
// return res;
        
//***************************Using HashMap***********************************     
        int l = nums.length;
        int[] sub = new int[l];
        int c = 0;
        int[] res = new int[2];
        Map<Integer,Integer> numMap = new HashMap<>();
        for(int i : nums){
            if(numMap.containsKey(target-i)){
                res[0]=c;
                res[1]=numMap.get(target-i);
                break;
            }
            numMap.put(i,c);
            c++;
        }


return res;
    }
}