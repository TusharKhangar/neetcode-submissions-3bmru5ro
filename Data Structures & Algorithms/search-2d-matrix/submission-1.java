class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        //considering it as a one line because it's sorted
        //0 to 11 all the index the condition is it's 2d
        //so [00,01,02,03]
            //[10,11,12,13]
            //[20,21,22,23]

        //considering the target is 10
        //we calcualte the row by dividing it by the row.length which gives us the row.
        //we calculate the mid using left and right and jump if the value is too small or too large
        // we calculate the left 
        int row = matrix.length - 1;
        int col = matrix[0].length - 1;
        
        for(int i = 0; i <= row; i++){
            for(int j = 0; j <= col; j++){
                if(matrix[i][j] == target){
                    return true;
                }
            }
        }
        return false;
    }
}
