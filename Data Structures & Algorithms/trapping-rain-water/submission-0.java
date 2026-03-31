class Solution {
    public int trap(int[] height) {
        int i = 0;
        int j = height.length - 1;
        int leftMax = height[i];
        int rightMax = height[j];
        int res = 0;
        while (i < j){
            if (leftMax < rightMax){
                i++;
                leftMax = Math.max(height[i], leftMax);
                res += leftMax - height[i];
            } else {
                j--;
                rightMax = Math.max(height[j], rightMax);
                res += rightMax-height[j];
            }
        }
        return res;
    }
}
