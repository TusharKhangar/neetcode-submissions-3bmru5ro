class Solution {
    public int maxArea(int[] heights) {
       int left = 0; 
       int right = heights.length-1;
       int area = 0;
       while(left < right){
        //0 th index where the height is 1 and at the right index where the height is 6
        //area = 7 
        //whicheber one of them is lesser we would be decrementing from that side in this case it is the left so we do left++;
        int width = right - left;
        int minheight = Math.min(heights[left], heights[right]);
        area = Math.max(area,(width * minheight));
        if(heights[left] < heights[right]){
            left++;
        }else{
            right--;
        }
       }
       return area;
    }
}
