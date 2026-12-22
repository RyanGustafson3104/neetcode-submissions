class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> map = new HashMap<>();
        if(s.length() != t.length()) return false;
        
        int index = 0;
        int length = s.length();

        while(index < length){
            map.put(s.charAt(index), map.getOrDefault(s.charAt(index), 0) + 1);
            map.put(t.charAt(index), map.getOrDefault(t.charAt(index), 0) - 1);
            index++;
        }

        for(Map.Entry<Character, Integer> set : map.entrySet()){
            if(set.getValue().intValue() != 0) return false;
        }

        return true;

    }
}
