class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n]; 
        int[] right = new int[n];
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            long prevDiff = (long) nums[i - 1] - nums[i - 2];
            long currDiff = (long) nums[i] - nums[i - 1];
            left[i] = (currDiff == prevDiff) ? left[i - 1] + 1 : 2;
        }
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            long currDiff = (long) nums[i + 1] - nums[i];
            long nextDiff = (long) nums[i + 2] - nums[i + 1];
            right[i] = (currDiff == nextDiff) ? right[i + 1] + 1 : 2;
        }
        int answer = 3; 
        for (int i = 0; i < n; i++) {
            answer = Math.max(answer, left[i]);
            answer = Math.max(answer, right[i]);
            if (i > 0) {
                answer = Math.max(answer, left[i - 1] + 1);
            }
            if (i + 1 < n) {
                answer = Math.max(answer, right[i + 1] + 1);
            }
        }
        for (int i = 1; i < n - 1; i++) {
            long gap = (long) nums[i + 1] - nums[i - 1];
            if (gap % 2 != 0) {
                continue;
            }
            long diff = gap / 2;
            int length = 3; 
            if (i >= 2 &&
                (long) nums[i - 1] - nums[i - 2] == diff) {
                length += left[i - 1] - 1;
            }
            if (i + 2 < n &&
                (long) nums[i + 2] - nums[i + 1] == diff) {
                length += right[i + 1] - 1;
            }
            answer = Math.max(answer, length);
        }
        return answer;
    }
}