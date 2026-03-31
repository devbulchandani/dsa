class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<Integer,Integer>();
        List<Integer>[] freq = new List[nums.length + 1];

        for (int i = 0; i < freq.length; i++){
            freq[i] = new ArrayList<>();
        }

        for (int i = 0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);       
        }
        
        for (Map.Entry<Integer,Integer> entry: map.entrySet()){
            freq[entry.getValue()].add(entry.getKey());
        }

        int[] res = new int[k];
        int j = 0;
        for (int i = freq.length - 1; i >= 0 && j < k; i--){
            for (int n : freq[i]){
                res[j] = n;
                j++;
                if (j == k) return res;
            }
        }
        return res;
    }
}
