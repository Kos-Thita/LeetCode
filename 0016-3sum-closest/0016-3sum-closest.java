class Solution {
    public int threeSumClosest(int[] nums, int target) {
         int n = nums.length;
        int d = Integer.MAX_VALUE;
        int ressum = 0;

        Arrays.sort(nums);

        for (int i = 0; i < n - 2; i++) {

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                int total = nums[i] + nums[left] + nums[right];

                if (total == target) {
                    return total;
                }

                int diff = Math.abs(total - target);

                if (diff < d) {
                    d = diff;
                    ressum = total;
                }

                if (total < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return ressum;
    }
}