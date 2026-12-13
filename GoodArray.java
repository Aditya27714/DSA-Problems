//Leetcode q.2784

class Solution {
    public boolean isGood(int[] nums) {
        int n=nums.length;
        if (n < 2) return false;
        Arrays.sort(nums);
        
   // if(nums[n-1]==nums[n-2])
        for(int i=0;i<n-1;i++){
         if(nums[i]!=i+1) return false;
            }
          if(nums[n-1]==nums[n-2]) return true;  
            
        
        return false;
    }
}