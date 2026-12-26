class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : nums)
            map.put(num, map.getOrDefault(num, 0) + 1);

        PriorityQueue<Integer> q = new PriorityQueue<>((a,b) -> map.get(b) - map.get(a));

        for(Map.Entry<Integer, Integer> pair : map.entrySet())
            q.offer(pair.getKey());
        
        int[] res = new int[k];

        for(int i = 0; i < res.length; i++)
            res[i] = q.poll();
        
        return res;
        
    }
}
