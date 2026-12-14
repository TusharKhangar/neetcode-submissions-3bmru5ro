class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        // if we go from left to right and with a window me move right one by one until we hit a duplicate we will remove that duplicate node from the zero position
        // we detect the duplicate with the help of the set.
        //we push one by one as soon as we detect duplicate we remove the value which is at the first position .
        Set<Character> set = new HashSet<>();
        int size = 0;
        for(int right = 0; right < s.length(); right++){
            if(!set.add(s.charAt(right))){
                while(set.contains(s.charAt(right))){
                    set.remove(s.charAt(left));
                    left++;
                }
            }
            set.add(s.charAt(right));
            size = Math.max(set.size(),size);
        }
        return size;
    }
}
