class Solution {
    public boolean isPalindrome(String s) {
        String fixedS = "";
        for(char c : s.toCharArray()){
            if(Character.isDigit(c) || Character.isLetter(c)){
                fixedS += c;
            }
        }

        fixedS = fixedS.toLowerCase();
        int a = 0;
        int b = fixedS.length() - 1;
        while(a <= b){
            if(fixedS.charAt(a) != fixedS.charAt(b)){
                return false;
            }

            a++;
            b--;
        }       

        return true; 
    }
}
