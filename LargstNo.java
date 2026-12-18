//leetcode Q.747

class Solution {
    public int dominantIndex(int[] nums) {
        int n=nums.length;
        Map<Integer,Integer> map=new HashMap <>();
        for(int i=0;i<n;i++){
         map.put(nums[i], i);       
     }
        Arrays.sort(nums);

        if(nums[n-2]*2 <= nums[n-1]){
            return map.get(nums[n-1]);
        }

        return -1;

    }
}