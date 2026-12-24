class Solution {
    public boolean isValid(String s) {
        ArrayDeque<Character> stack = new ArrayDeque<>();
        HashMap<Character, Character> map = new HashMap<>();

        map.put('}', '{');
        map.put(')', '(');
        map.put(']', '[');

        for(int i = 0; i < s.length(); i++){
            char curr = s.charAt(i);
            if(!map.containsKey(curr))
                stack.push(curr);
            else{
                if(stack.isEmpty() || stack.pop() != map.get(curr))
                    return false;
            }
            
        }

        return stack.isEmpty();

    }
}
