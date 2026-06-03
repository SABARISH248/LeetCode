class Solution {
    int f(int[] nums, int k) {
        int l = 0, sum = 0, count = 0;

        for (int r = 0; r < nums.length; r++) {
            sum += nums[r];

            while (sum > k) {
                sum -= nums[l++];
            }

            count += (r - l + 1);
        }

        return count;
    }

    public int numSubarraysWithSum(int[] nums, int goal) {
        int f1 = f(nums, goal);

        if (goal == 0) return f1;

        int f2 = f(nums, goal - 1);

        return f1 - f2;
    }
}