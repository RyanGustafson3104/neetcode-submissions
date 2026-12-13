class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        int n = nums.size();
        std::unordered_map<int, int> dict;

        for(int i = 0; i < n; i++){
            const int diff = target - nums[i];
            if(dict.contains(diff)){
                return { dict[diff], i };
            }
            else{
                dict[nums[i]] = i;
            }
        }
    }
};
