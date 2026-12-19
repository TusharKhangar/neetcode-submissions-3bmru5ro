class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int size = 0;
        int left = 0;
        for(int right = 0; right < s.length(); right++){
            if(set.contains(s.charAt(right))){
                while(set.contains(s.charAt(right))){
                    set.remove(s.charAt(left++));
                }
            }
            set.add(s.charAt(right));
            size = Math.max(size,set.size());
        }
        return size;
    }
}
