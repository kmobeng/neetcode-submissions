class Solution {
    public boolean isAnagram(String s, String t) {
        int[] result = new int[26];

		for(char ch: s.toCharArray()){
			result[ch - 'a'] += 1;
		}

		for(char ch: t.toCharArray()){
			result[ch- 'a'] -= 1;
		}

		for(int r: result){
			if(r != 0){
				return false;
			}
		}

		return true;
    }
}
