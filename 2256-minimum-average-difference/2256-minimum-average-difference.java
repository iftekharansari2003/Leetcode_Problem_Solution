
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] prefix = new long[n];
        prefix[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        long totalSum = prefix[n - 1];
        long minAvg = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            long leftSum = prefix[i];
            long leftAvg = leftSum / (i + 1);

            long rightAvg = 0;

            if (i != n - 1) {
                long rightSum = totalSum - leftSum;
                rightAvg = rightSum / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minAvg) {
                minAvg = diff;
                ans = i;
            }
        }

        return ans;
    }
}
