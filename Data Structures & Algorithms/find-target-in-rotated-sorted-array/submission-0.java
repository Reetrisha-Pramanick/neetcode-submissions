class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int low = 0, high = n - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (nums[mid] == target) return mid;
            // else check if the left half is sorted or not
            if (nums[low] <= nums[mid]) {
                // check if the target exists in left half or not
                if (target >= nums[low] && target <= nums[mid]) {
                    high = mid - 1; // then eliminate the right search space
                } else {
                    low = mid + 1; // else eliminate the left search space
                }
            } else {
                // check if the target exists in right half or not
                if (target >= nums[mid] && target <= nums[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }
}
