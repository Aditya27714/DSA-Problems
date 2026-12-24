//Leetcode Q.4132

class Solution {
    public int[] rearrangeArray(int[] nums, long k) {

        Arrays.sort(nums);

       long total=0;
        for(int num : nums){
            total+=num;
        }
        if(total ==k) return new int[]{};

        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(sum==k){
                int j=nums.length-1;

                if(nums[j]>nums[i]){
                    int temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp;
                }

                else {
                    if(i==0 || nums[0]== nums[j]) return new int[]{};
                    int temp=nums[0];
                    nums[0]=nums[j];
                    nums[j]=temp;
                    
                }
                break;
                
            }
        }
        return nums;
    }
}