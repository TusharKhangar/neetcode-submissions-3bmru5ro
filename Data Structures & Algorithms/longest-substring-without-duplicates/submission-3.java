class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0;
        int result = 0;
        for(int right = 0; right < s.length(); right++){
            if(!set.contains(s.charAt(right))){
                set.add(s.charAt(right));
            }
            else{
                while(set.contains(s.charAt(right))){
                    set.remove(s.charAt(left++));
                }
                set.add(s.charAt(right));
            }
            result = Math.max(set.size(), result);
        }
        return result;
    }
}
