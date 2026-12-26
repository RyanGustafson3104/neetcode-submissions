class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] pre = new int[nums.length];
        int[] res = new int[nums.length];
        pre[0] = 1;
        res[res.length - 1] = 1;

        for(int i = 1; i < nums.length; i++)
            pre[i] = nums[i - 1] * pre[i - 1];
        
        for(int i = nums.length - 2; i >= 0; i--)
            res[i] = nums[i + 1] * res[i + 1];


        for(int i = 0; i < nums.length; i++)
            res[i] = pre[i] * res[i];

        return res;
        
    }
}  
