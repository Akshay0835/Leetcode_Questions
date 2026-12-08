class Solution {
    public int minimumAverageDifference(int[] nums) {
        int ll = 1;
        int rl = nums.length - 1;

        long tsum = 0;

        for (int i = 0; i < nums.length; i++) {
            tsum += nums[i];
        }

        long sum = 0;
        long ans = Long.MAX_VALUE;
        int index = -1;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];

            long leftsum = tsum - sum;

            long leftAvg = sum / ll;
            long rightAvg = 0;

            if (rl != 0) {
                rightAvg = leftsum / rl;
            }

            long avg = Math.abs(leftAvg - rightAvg);

            if (avg < ans) {
                ans = avg;
                index = i;
            }

            ll++;
            rl--;
        }

        return index;
    }
}