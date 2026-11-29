class Solution {
    public boolean isValid(String s) {
        Stack<Character> para = new Stack<Character>();
        HashMap<Character, Character> map = new HashMap<Character, Character>();

        map.put('(', ')');
        map.put('{', '}');
        map.put('[', ']');

        for(char i: s.toCharArray()){
            Character value = map.get(i);
            if(value != null){
                para.push(i);
            }else{
                if(para.isEmpty() || map.get(para.pop()) != i){
                    return false;
                }
            }
        }
        return para.isEmpty();
    }
}
