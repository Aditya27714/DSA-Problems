//Leetcode Q.2442

class Solution {
    public int countDistinctIntegers(int[] nums) {
      List<Integer> list = new ArrayList<>() ;
      
      for(int n : nums) {
          list.add(n);
      }
      
      for(int n : nums){
          int rev=0;
          while(n>0){
              int digit =n%10;
              rev=rev*10 +digit;
              n=n/10;
          }
          list.add(rev);
      }
      Set<Integer> set = new HashSet<>(list);
      
      return set.size();
      
    }
}