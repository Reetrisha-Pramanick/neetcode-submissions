class Solution {
    public int searchInsert(int[] nums, int x) {
        int n = nums.length; //length of the array
       int low = 0, high = n-1;
       int ans = n;
       while(low <= high)
       {
        int mid = (low+high)/2; //the mid of the array
        if(nums[mid] >= x)
        {
            ans = mid; //maybe an answer
            high = mid-1; //look left for a better answer in the right
        }
        else
        {
            low = mid+1; //look to the right
        }
       }
       return ans;
    }
}