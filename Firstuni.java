//Leetcode Q.3866

class Solution {
    public int firstUniqueEven(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        for (int n: nums) {

            if (map.get(n) == 1 && n % 2 == 0) {
                return n;
            }
        }

        return -1;
    }
} 