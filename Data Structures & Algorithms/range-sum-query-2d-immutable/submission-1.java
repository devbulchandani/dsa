class NumMatrix {
    private int[][] matrix;
    private int[][] prefix;
    public NumMatrix(int[][] matrix) {
        this.matrix = matrix;
        int[][] prefix = new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++){
            int sum = 0;
            for (int j = 0; j < matrix[0].length; j++){
                sum += matrix[i][j]; 
                prefix[i][j] = sum;
            }
        }
        this.prefix = prefix;
    }
       
    //    0 1 2 3 4
    ///0- 3 0 1 4 2
    ///1- 5 6 3 2 1
    ///2- 1 2 0 1 5
    ///3- 4 1 0 1 7
    ///4 -1 0 3 0 5
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        int sum = 0;
        for (int i = row1; i <= row2; i++){
            if (col1 != 0){
                sum += prefix[i][col2] - prefix[i][col1 - 1];
            } else {
                sum += prefix[i][col2];
            }
            
        }
        return sum;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */