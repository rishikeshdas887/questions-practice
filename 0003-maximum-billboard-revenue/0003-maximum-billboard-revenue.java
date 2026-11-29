class Solution {
    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
         int n = positions.length;
        long[] pref = new long[n];
        long[] suff = new long[n];

        // 1. Prefix DP: max normal revenue from 0 to i
        int left = 0;
        for (int i = 0; i < n; i++) {
            while (left < i && (long) positions[i] - positions[left] >= gap) {
                left++;
            }
                   // left - 1 is the rightmost valid city at least 'gap' away
            long take = revenue[i] + (left > 0 ? pref[left - 1] : 0);
            long skip = (i > 0 ? pref[i - 1] : 0);
            pref[i] = Math.max(take, skip);
        }

        // 2. Suffix DP: max normal revenue from i to n - 1
        int right = n - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (right > i && (long) positions[right] - positions[i] >= gap) {
                right--;
            }
                        // right + 1 is the leftmost valid city at least 'gap' away
            long take = revenue[i] + (right < n - 1 ? suff[right + 1] : 0);
            long skip = (i < n - 1 ? suff[i + 1] : 0);
            suff[i] = Math.max(take, skip);
        }
     // 3. Base answer: using 0 digital billboards
        long maxTotal = pref[n - 1];

        // 4. Try making city i's billboard digital (needs 2 * gap clearance on both sides)
        long doubleGap = 2L * gap;
        int l2 = 0;
        int r2 = 0;

        
        for (int i = 0; i < n; i++) {
            while (l2 < i && (long) positions[i] - positions[l2] >= doubleGap) {
                l2++;
            }
             while (r2 < n && (long) positions[r2] - positions[i] < doubleGap) {
                r2++;
            }
                        long leftBest = (l2 > 0) ? pref[l2 - 1] : 0;
            long rightBest = (r2 < n) ? suff[r2] : 0;
            long digitalVal = (long) boost * revenue[i];

      maxTotal = Math.max(maxTotal, leftBest + digitalVal + rightBest);
        }

        return maxTotal;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna