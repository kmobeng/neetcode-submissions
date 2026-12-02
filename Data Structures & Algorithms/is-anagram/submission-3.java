class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> countS = new HashMap<Character, Integer>();
        HashMap<Character, Integer> countJ = new HashMap<Character, Integer>();

        if (s.length() != t.length()) return false;

        for(int i=0; i < s.length(); i ++){
            char c = s.charAt(i);

            countS.put(c, countS.getOrDefault(c,0) + 1);
        }

        for(int i = 0; i < t.length(); i++){
            char c = t.charAt(i);

            countJ.put(c, countJ.getOrDefault(c,0) + 1);
        }

        boolean isAnagram = countS.equals(countJ);
        return isAnagram;
    }
}
