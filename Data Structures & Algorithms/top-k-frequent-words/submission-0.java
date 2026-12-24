class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String, Integer> map = new HashMap<>();

        for(String word : words)
            map.put(word, map.getOrDefault(word, 0) + 1);
        
        PriorityQueue<String> q = new PriorityQueue<>((a, b) -> {
            int numCompare = map.get(b) - map.get(a);

            return (numCompare != 0) ? numCompare : a.compareTo(b);
        });

        for(Map.Entry<String, Integer> pair : map.entrySet())
            q.offer(pair.getKey());

        List<String> result = new ArrayList<>();

        for(int i = 0; i < k; i++)
            result.add(q.poll());

        return result;
        
    }
}
