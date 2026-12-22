class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        HashMap<Character, Character> map = new HashMap<>(); // < ], [ >
        map.put(')', '(');
        map.put('}', '{');
        map.put(']', '[');

        for(int i = 0; i < s.length(); i++){
            if(map.get(s.charAt(i)) == null)
                stack.push(s.charAt(i));
            else{
                if(stack.isEmpty() || !(stack.peek().equals(map.get(s.charAt(i)))))
                    return false;
                else
                    stack.pop();
            }
        }

        return stack.isEmpty();
    }
}
