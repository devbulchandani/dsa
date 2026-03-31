class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int top = 0;
        int n = asteroids.length;
        int[] res = new int[n];

        for (int ast : asteroids){
            boolean destroyed = false;
            while (top > 0 && res[top - 1] > 0 && ast < 0){
                int peek = res[top - 1];
                if (peek < Math.abs(ast)){
                    top--;
                    continue;
                } else if (peek == Math.abs(ast)){
                    top--;
                    destroyed = true;
                    break;
                } else {
                    destroyed = true;
                    break;
                }
            }
            if (!destroyed) {
                res[top] = ast;
                top++;
            }
        }
        return Arrays.copyOfRange(res, 0, top);
    }
}