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
                Character prev= para.peek();
                if(map.get(prev) == i){
                    para.pop();
                }else{
                    return false;
                }
            }
        }
        return true;
    }
}
