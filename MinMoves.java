/Leetcode Q.3736

class Solution {
    public int minMoves(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);

        int diff=0;

        for(int i=0;i<n;i++){
            diff+=nums[n-1]-nums[i];
        }

        return diff;
    }
}