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
        int left = 0;
        int right = (matrix[0].length * matrix.length)-1;
        int rows = matrix.length;
        int cols = matrix[0].length;
        while(left <= right){
            int mid = (left+right)/2;
            int midval = matrix[mid/cols][mid%cols];
            if(target == midval){
                return true;
            }else if( target < midval){
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return false;
    }
}
