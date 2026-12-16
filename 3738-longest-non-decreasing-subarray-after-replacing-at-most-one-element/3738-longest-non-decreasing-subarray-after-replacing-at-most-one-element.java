class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = nums[i] >= nums[i - 1] ? left[i - 1] + 1 : 1;
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = nums[i] <= nums[i + 1] ? right[i + 1] + 1 : 1;
        }

        int answer = 1;
        for (int len : left) {
            answer = Math.max(answer, len);
        }

        for (int i = 0; i < n; i++) {
            int leftLen = (i > 0) ? left[i - 1] : 0;
            int rightLen = (i + 1 < n) ? right[i + 1] : 0;

            if (i > 0 && i + 1 < n && nums[i - 1] > nums[i + 1]) {
                answer = Math.max(answer, Math.max(leftLen, rightLen) + 1);
            } else {
                answer = Math.max(answer, leftLen + rightLen + 1);
            }
        }

        return answer;
    }
}