class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> pairs = Map.of('}', '{' , ']', '[', ')', '(');

        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()){
            if(pairs.containsKey(c)){
                if(!stack.isEmpty() && stack.peek() == pairs.get(c)){
                    stack.pop();
                }else{
                    return false;
                }
            }else{
                stack.push(c);
            }
        }

        return stack.isEmpty();
    }
}
