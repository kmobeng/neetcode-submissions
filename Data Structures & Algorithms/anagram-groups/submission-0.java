class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> strmap = new HashMap<>();

        for(String word : strs){
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sort = new String(chars);
            strmap.putIfAbsent(sort, new ArrayList<>());
            strmap.get(sort).add(word);
        }

        List<List<String>> result = new ArrayList<>();
        for(List<String> anagrams : strmap.values()){
            result.add(anagrams);
        }

        return result;
    }
}
