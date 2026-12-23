class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++)
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        
        int out = Integer.MAX_VALUE;
        for(Map.Entry<Character, Integer> pair : map.entrySet()){
            if(pair.getValue() == 1 && s.indexOf(pair.getKey()) < out)
                out = s.indexOf(pair.getKey());
        }

        return (out < Integer.MAX_VALUE) ? out : -1;
        
    }
}