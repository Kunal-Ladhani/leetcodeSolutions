class Solution {
    public int maxProduct(int[] nums) {
        return optimized(nums);
    }

    private static int optimized(int[] arr) {
        int n = arr.length, ans = Integer.MIN_VALUE;
        int prefix = 1;
        int suffix = 1;
        
        for (int i=0; i<n; i++) {
            if (prefix == 0)    prefix = 1;
            if (suffix == 0)    suffix = 1;

            prefix = prefix * arr[i];
            suffix = suffix * arr[n-i-1];

            ans = Math.max(ans, Math.max(prefix, suffix));

        }

        return ans;
    }

    
}