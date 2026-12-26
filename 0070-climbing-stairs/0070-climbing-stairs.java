
class Solution {
    public int climbStairs(int n) {

        // Base cases:
        // There is 1 way to climb 1 stair.
        if (n == 1) {
            return 1;
        }

        // There are 2 ways to climb 2 stairs:
        // 1 + 1 or 2.
        if (n == 2) {
            return 2;
        }

        // Ways to reach the previous two stairs.
        int prev2 = 1; // Ways to reach stair 1.
        int prev1 = 2; // Ways to reach stair 2.

        // Calculate the number of ways for each stair.
        for (int i = 3; i <= n; i++) {

            // Current ways = previous stair + two stairs back.
            int current = prev1 + prev2;

            // Update previous values for the next iteration.
            prev2 = prev1;
            prev1 = current;
        }

        // Return the total number of ways to reach stair n.
        return prev1;
    }
}
