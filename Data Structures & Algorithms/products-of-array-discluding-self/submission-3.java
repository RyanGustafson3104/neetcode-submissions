class Solution {
    public int[] productExceptSelf(int[] nums) {
        final int SIZE = nums.length;
        int[] res = new int[SIZE];
        res[0] = 1;

        for(int i = 1; i < SIZE; i++)
            res[i] = nums[i - 1] * res[i - 1];
        
        int suffix = 1;

        for(int i = SIZE - 1; i >= 0; i--){
            res[i] *= suffix;
            suffix *= nums[i];
        }

        return res;
    }
}  
