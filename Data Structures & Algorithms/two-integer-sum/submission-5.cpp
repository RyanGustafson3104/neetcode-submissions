class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        std::unordered_map<int, int> dict;

        for(int i = 0; i < nums.size(); i++){
            const int diff = target - nums[i];
            if(dict.contains(diff)){
                return vector<int> { dict[diff], i };
            }
            else{
                dict[nums[i]] = i;
            }
        }
    }
};
