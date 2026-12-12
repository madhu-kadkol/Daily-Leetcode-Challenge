class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long smallest = nums[0];
        long secondSmallest = nums[1];
        long secondLargest = nums[n - 2];
        long largest = nums[n - 1];
        long limit = 100_000L;
        return Math.max(
            Math.max(smallest * secondSmallest * limit,
                     secondLargest * largest * limit),
            smallest * largest * -limit
        );
    }
}