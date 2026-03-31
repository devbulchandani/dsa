class NumMatrix {
    private int[][] matrix;
    private int[][] prefix;
    public NumMatrix(int[][] matrix) {
        this.matrix = matrix;
        int rows = matrix.length;
        int cols = matrix[0].length;

        int[][] prefix = new int[rows + 1][cols + 1];
        for (int i = 0; i < rows;i++){
            int sum = 0;
            for (int j = 0; j < cols; j++){
                sum += matrix[i][j];
                int above = prefix[i][j + 1];
                prefix[i + 1][j + 1] = sum + above;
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
        row1++; row2++; col1++; col2++;
        int fullSum = prefix[row2][col2];
        int aboveSum = prefix[row1 - 1][col2];
        int leftSum = prefix[row2][col1 - 1];
        int diagonal = prefix[row1 - 1][col1 - 1];
        int sum = fullSum - aboveSum - leftSum + diagonal;
        return sum;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */