class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length-1;
        int sum = 0;
        int [] result = new int[2];
        for(int i =0; i < numbers.length && left < right; i++){
            sum = numbers[left] + numbers[right];
            if(sum == target){
                result[0] = left+1;
                result[1] = right+1;
                return result;
            }
            if(sum < target) 
            {
                left++;
                continue;
            }
            else if(sum > target) {
                right--;
                continue;
            }
            left++;
            right--;
        }
        return result;
    }
}
