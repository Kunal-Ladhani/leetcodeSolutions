class Solution {
    public int majorityElement(int[] nums) {
        int candidate = nums[0];
        int n = nums.length;
        int count = 1;
        for (int i=1; i<n; ++i) {
            if (count == 0)
                candidate = nums[i];

            if (nums[i] == candidate)
                count++;
            else
                count--;
        }
        return candidate;
    }
}