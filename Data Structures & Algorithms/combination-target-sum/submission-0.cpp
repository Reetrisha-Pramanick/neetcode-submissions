
class Solution {
public:
    void getAllCombin(vector<int>& nums, int idx, int target,
                      vector<vector<int>>& ans, vector<int>& combin)
    {
        if(target == 0)
        {
            ans.push_back(combin);
            return;
        }

        if(target < 0 || idx == nums.size())
        {
            return;
        }

        // Take
        combin.push_back(nums[idx]);
        getAllCombin(nums, idx, target-nums[idx], ans, combin);

        // Backtrack
        combin.pop_back();

        // Skip
        getAllCombin(nums, idx+1, target, ans, combin);
    }

    vector<vector<int>> combinationSum(vector<int>& nums, int target) {
        vector<vector<int>> ans;
        vector<int> combin;

        getAllCombin(nums, 0, target, ans, combin);

        return ans;
    }
};
