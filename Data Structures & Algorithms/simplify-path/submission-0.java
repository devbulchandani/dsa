class Solution {
    public String simplifyPath(String path) {
        List<String> st = new ArrayList<>();
        String[] arr = path.split("/");
        for (int i = 0; i < arr.length; i++){
            String str = arr[i];
            if (str.equals("..")){
                if (!st.isEmpty()){
                    st.remove(st.size() - 1);
                }
            } else if (!str.isEmpty() && !str.equals(".")) {
                st.add(str);
            }
        }
        return "/" + String.join("/", st);
    }
}