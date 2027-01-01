class Solution {
    private static int findSumBetween(int[] nums, int n, int i, int j) {
        int sum = 0;
        for (int p=i; p<=j; p++) {
            sum += nums[p];
        }
        return sum;
    }

    private static int naive(int[] nums) {
        int n = nums.length, max = Integer.MIN_VALUE;
        for(int i=0; i<n; i++) {
            for (int j=i; j<n; j++) {
                int sum = findSumBetween(nums, n, i, j);
                max = Math.max(max, sum);
            }
        }        
        return max;
    }

    private static int optimized(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0]; // edge case of 1 ele only

        int maxSum = Integer.MIN_VALUE;
        int runningSum = 0;
        int curr = 0;
        while (curr < n) {
            runningSum += nums[curr];
            if (runningSum >= maxSum)
                maxSum = runningSum;
            if (runningSum <= 0)
                runningSum = 0;
            curr++;
        }

        return maxSum;
    }

    public int maxSubArray(int[] nums) {
        return optimized(nums);
    }
}