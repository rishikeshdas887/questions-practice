class Solution {
        private long[] bitSum;
    private long[] bitWeighted;
    private int n;

    public List<Long> rangeWeightedSum(int[] nums, int[][] queries) {


        n = nums.length;
        bitSum = new long[n + 1];
        bitWeighted = new long[n + 1];
          // Build initial Fenwick Trees
        for (int i = 0; i < n; i++) {
            add(bitSum, i + 1, nums[i]);
            add(bitWeighted, i + 1, (long) (i + 1) * nums[i]);
        }
         List<Long> ans = new ArrayList<>();

        for (int[] q : queries) {
            if (q[0] == 1) {
                int idx = q[1];
                long newVal = q[2];
                long diff = newVal - nums[idx];
                nums[idx] = (int) newVal;

                
                add(bitSum, idx + 1, diff);
                add(bitWeighted, idx + 1, (long) (idx + 1) * diff);
            } else {
                int l = q[1];
                int r = q[2];

                long totalSum = rangeQuery(bitSum, l + 1, r + 1);
                long weightedSum = rangeQuery(bitWeighted, l + 1, r + 1);
                        ans.add(weightedSum - (long) l * totalSum);
            }
        }

        return ans;
    }
          private void add(long[] bit, int idx, long delta) {
        while (idx <= n) {
            bit[idx] += delta;
            idx += idx & -idx;
        }
    }
        private long query(long[] bit, int idx) {
        long sum = 0;
        while (idx > 0) {
            sum += bit[idx];
            idx -= idx & -idx;
        }
        return sum;
    }
        private long rangeQuery(long[] bit, int l, int r) {
        return query(bit, r) - query(bit, l - 1);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna