class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        Map<Integer, Integer> map= new HashMap<Integer, Integer>();
        for (int i = 0; i < n; i++){
            int num = target - nums[i];
            if (map.containsKey(num)){
                return new int[]{map.get(num), i};
            }
            map.put(nums[i], i);

        }
        return new int[]{};

    }
}
