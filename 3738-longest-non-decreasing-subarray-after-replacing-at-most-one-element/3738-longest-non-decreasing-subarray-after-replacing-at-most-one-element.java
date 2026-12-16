class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        // Base case: single-element array is always non-decreasing
        if (n <= 1) {
            return n;
        }

        // left[i] = length of the longest non-decreasing subarray ending at i
        int[] left = new int[n];
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // right[i] = length of the longest non-decreasing subarray starting at i
        int[] right = new int[n];
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int maxLen = 1;

        // Try replacing each index i as the modified element
        for (int i = 0; i < n; i++) {
            // Lengths of valid non-decreasing segments on the left and right of i
            int leftLen = (i > 0) ? left[i - 1] : 0;
            int rightLen = (i + 1 < n) ? right[i + 1] : 0;

            // Case 1: Bridge both sides through the replaced element nums[i]
            // This is valid if i is at an array boundary, or nums[i - 1] <= nums[i + 1]
            // (so the replaced nums[i] can take a value between them).
            if (i == 0 || i == n - 1 || nums[i - 1] <= nums[i + 1]) {
                maxLen = Math.max(maxLen, leftLen + 1 + rightLen);
            }

            // Case 2: Replace nums[i] to extend only the left side (e.g., set nums[i] >= nums[i-1])
            maxLen = Math.max(maxLen, leftLen + 1);

            // Case 3: Replace nums[i] to extend only the right side (e.g., set nums[i] <= nums[i+1])
            maxLen = Math.max(maxLen, 1 + rightLen);
        }

        return maxLen;
    }
}