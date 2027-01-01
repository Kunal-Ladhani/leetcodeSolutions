class Solution {
    public int[] twoSum(int[] nums, int target) {
        // not necessarily sorted so we cant use the 2ptr approach
        // we will have to use the x and xComp approach

        // we need to return the index not the no itself
        // so we should keep track of the no and its idx too!
        // so we will use a HM
        // k == ele, v == idx

        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();
        for (int i=0; i<n; ++i) {
            int comp = target - nums[i];
            if (map.containsKey(comp)) {
                return new int[]{i, map.get(comp)};
            } else {
                map.put(nums[i], i);
            }
        }
        return new int[2];
    }
}