class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;
        Map<Character,Integer> map1 = new HashMap<>();
        Map<Character,Integer> map2 = new HashMap<>();
        for(char ch : s1.toCharArray()){
            map1.put(ch, map1.getOrDefault(ch, 0)+1);
        }
        for(int i = 0; i < s1.length(); i++){
            map2.put(s2.charAt(i),map2.getOrDefault(s2.charAt(i), 0)+1);
        }
        if(map1.equals(map2)) return true;
        
        for(int right = s1.length(); right < s2.length(); right++){
            map2.put(s2.charAt(right),map2.getOrDefault(s2.charAt(right), 0)+1);
            if(map2.get(s2.charAt(right-s1.length())) > 1) map2.put(s2.charAt(right-s1.length()), (map2.get(s2.charAt(right-s1.length()))-1));
            else map2.remove(s2.charAt(right-s1.length()));
            if(map2.equals(map1)) return true;
        }
        return false;
    }
}
