class Solution {
    public boolean checkInclusion(String s1, String s2) {
       // we can actually use the map here and compare both of them 
       if(s2.length() < s1.length()) return false;
       //have to check if s2 contains the s1 permutation string.charAt
    //    here the window size is fixed which is s1.length() just check s2 from left to right and removing the old character and adding up the new one

    //let's say if we are using the character array here in which we are going to have 
    //s1 is going to have a character array which is going to be defined and we check if array of s1 is equal to s2 i think we are going to add only those elements and keeping the array size of both of the character array the same i.e.
    int arr1[] = new int[26];
    int arr2[] = new int[26];
    for(int i =0; i < s1.length(); i++){
        arr1[s1.charAt(i) - 'a']++;
        arr2[s2.charAt(i) - 'a']++;
    }
    
    if(Arrays.equals(arr1,arr2)) return true;
    for(int right = s1.length(); right < s2.length(); right++){
        // we add the new character in the second array and remove the old one 
        arr2[s2.charAt(right) - 'a']++;
        arr2[s2.charAt(right - s1.length()) - 'a']--;
        if(Arrays.equals(arr1,arr2)) return true;
    }

    return false;
    }
}
