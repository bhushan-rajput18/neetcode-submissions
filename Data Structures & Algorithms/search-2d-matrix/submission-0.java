class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int rows = matrix.length;

        for(int i=0; i<rows; i++)
        {
            int cols = matrix[i].length;
            for(int j=0; j<cols; j++)
            {
                if(matrix[i][j] == target)
                {
                    return true;
                }
            }
        }

        return false;
    }
}
