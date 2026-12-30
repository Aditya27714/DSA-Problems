//Leetcode Q.451

class Solution {
    public String frequencySort(String s) {
         HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int maxFreq = 0;
        for (int freq : map.values()) {
            maxFreq = Math.max(maxFreq, freq);
        }

        StringBuilder ans = new StringBuilder();

        for (int freq = maxFreq; freq >= 1; freq--) {
            for (char ch : map.keySet()) {
                if (map.get(ch) == freq) {
                    for (int i = 0; i < freq; i++) {
                        ans.append(ch);
                    }
                }
            }
        }

        return ans.toString();
    }
}