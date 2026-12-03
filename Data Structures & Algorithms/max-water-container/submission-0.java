class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length-1;
        int result = 0;
        while(left < right){
            // we calculate the width of the both the left and the right
            int width = right - left;
            int height = Math.min(heights[left],heights[right]);
            result = Math.max(width*height,result);
            if(heights[left] < heights[right]) left++;
            else if(heights[right] < heights[left]) right--;
            else{
                left++;
                right--;
            }
        }
        return result;
    }
}
