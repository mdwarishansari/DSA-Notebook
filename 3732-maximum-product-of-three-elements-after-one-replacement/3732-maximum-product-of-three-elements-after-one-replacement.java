class Solution {
    public long maxProduct(int[] nums) {
        long maxAbs1 = 0;
        long maxAbs2 = 0;

        for (int num : nums) {
            long abs = Math.abs((long) num);

            if (abs >= maxAbs1) {
                maxAbs2 = maxAbs1;
                maxAbs1 = abs;
            } else if (abs > maxAbs2) {
                maxAbs2 = abs;
            }
        }

        return maxAbs1 * maxAbs2 * 100000L;
    }
}