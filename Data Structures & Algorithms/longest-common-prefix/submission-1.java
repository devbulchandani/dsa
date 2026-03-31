class Solution {
    public String longestCommonPrefix(String[] strs) {
        //sort
        //compare only first and last string
        if (strs.length == 1) {
            return strs[0];
        }
        int n = strs.length;
        Arrays.sort(strs);
        int N = Math.min(strs[0].length(), strs[n - 1].length());
        for (int i = 0; i < N; i++ ){
            if (strs[0].charAt(i) != strs[n-1].charAt(i)){
                return strs[0].substring(0, i);
            }
        }
        return strs[0];
    }
}