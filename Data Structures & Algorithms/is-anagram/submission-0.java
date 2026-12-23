class Solution {
    public boolean isAnagram(String s, String t) {
     // compare the lengths 
    if (s.length() != t.length()){
        return false;
    }
    // make a map 
    Map<Character, Integer> count = new HashMap <>();
    
    // For loop for string s

    for (char c : s.toCharArray()){
        count.put(c, count.getOrDefault(c, 0) + 1);
    }
    // For loop for string t
    for (char c: t.toCharArray()){
        count.put(c, count.getOrDefault(c, 0) - 1);
    
    if (count.get(c) < 0){

        return false;
    }
    
    }
    return true;
}
}
