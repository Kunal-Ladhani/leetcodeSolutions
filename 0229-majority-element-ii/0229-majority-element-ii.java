class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int n = nums.length;
        int count1 = 0, count2 = 0;
        int can1 = 0, can2 = 0;
        for (int i=0; i<n; i++) {
            if (nums[i] == can1) {
                count1++;
            } else if (nums[i] == can2) {
                count2++;
            } else if (count1 == 0) {
                can1 = nums[i];
                count1 = 1;
            } else if (count2 == 0) {
                can2 = nums[i];
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        // verification pass
        count1 = 0;
        count2 = 0;
        for (int i=0; i<n; ++i) {
            if (nums[i] == can1)
                count1++;
            else if (nums[i] == can2) {
                count2++;
            }
        }

        if (count1 > n/3) ans.add(can1);
        if (count2 > n/3) ans.add(can2);
        Collections.sort(ans);
        return ans;
    }
}