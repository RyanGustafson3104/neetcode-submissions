class Solution {
    public int missingNumber(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for(int num : nums)
            list.add(num);
            
        list.sort((a,b) -> a - b);

        for(int i = 0; i < list.size(); i++){
            if(list.get(i) != i)
                return i;
        }

        return list.size();
    }
}
