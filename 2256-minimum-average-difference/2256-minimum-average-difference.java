class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        
        // Use long to prevent integer overflow during summation.
        // The constraints usually allow nums[i] up to 10^5 and n up to 10^5,
        // so the sum can exceed Integer.MAX_VALUE.
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int resultIndex = 0;

        for (int i = 0; i < n; i++) {
            // Add current number to left sum
            leftSum += nums[i];
            
            // Calculate right sum
            long rightSum = totalSum - leftSum;

            // Calculate number of elements in left and right partitions
            int leftCount = i + 1;
            int rightCount = n - i - 1;

            // Calculate averages
            // Integer division in Java automatically rounds down, which matches the requirement
            long leftAvg = leftSum / leftCount;
            
            // Special case: If rightCount is 0, average is considered 0
            long rightAvg = (rightCount == 0) ? 0 : rightSum / rightCount;

            // Calculate absolute difference
            long currentDiff = Math.abs(leftAvg - rightAvg);

            // Update result if we found a strictly smaller difference.
            // We use strictly less (<) because if there is a tie, we want the smallest index,
            // and we iterate from 0 to n-1.
            if (currentDiff < minDiff) {
                minDiff = currentDiff;
                resultIndex = i;
            }
        }

        return resultIndex;
    }
}