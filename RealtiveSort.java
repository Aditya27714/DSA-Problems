//Leetcode Q.1122

class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int n : arr1)
            map.put(n, map.getOrDefault(n, 0) + 1);

        int idx = 0;

        for(int n : arr2) {
            int freq = map.remove(n);
            while(freq-- > 0)
                arr1[idx++] = n;
        }

        List<Integer> list = new ArrayList<>(map.keySet());
        Collections.sort(list);

        for(int n : list) {
            int freq = map.get(n);
            while(freq-- > 0)
                arr1[idx++] = n;
        }

        return arr1;
    }
}