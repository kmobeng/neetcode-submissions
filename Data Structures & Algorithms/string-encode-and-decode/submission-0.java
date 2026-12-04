class Solution {

    public String encode(List<String> strs) {
        String enc = "";
        for(String str: strs){
            enc = enc + str.length() + "#" + str;
        }

        return enc;
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            String num = "";
            while (str.charAt(i) != '#') {
                num += str.charAt(i);
                i++;
            }
            i++;

            int len = Integer.parseInt(num);

            String word = "";
            for (int j = i; j < i + len; j++) {
                word += str.charAt(j);
            }
            result.add(word);

            i += len; 
        }
        return result;
    }
}
