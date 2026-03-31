class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;

        while (i < j){
            char a = Character.toLowerCase(s.charAt(i));
            if (!Character.isLetterOrDigit(a)){
                i++;
                continue;
            }
            char b = Character.toLowerCase(s.charAt(j));
             if (!Character.isLetterOrDigit(b)){
                j--;
                continue;
            }
            if ( a != b) return false;
            i++;
            j--;
        }
        return true;
    }
}
