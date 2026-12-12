class Solution {
    private int maxOr = 0;
    private int count = 0;

    public int countMaxOrSubsets(int[] nums) {
        for (int num : nums) {
            maxOr |= num;
        }

        dfs(nums, 0, 0);
        return count;
    }

    private void dfs(int[] nums, int index, int currentOr) {
        if (index == nums.length) {
            if (currentOr == maxOr && currentOr != 0) {
                count++;
            } else if (currentOr == maxOr && maxOr == 0) {
                // Only non-empty subsets count; if maxOr is 0, empty subset isn't counted
            }
            return;
        }

        // Choice 1: Include nums[index]
        dfs(nums, index + 1, currentOr | nums[index]);

        // Choice 2: Exclude nums[index]
        dfs(nums, index + 1, currentOr);
    }
}