class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        // The constraints state the answer is within [1, 2 * 10^9].
        // We use long for binary search bounds to be safe and avoid overflow during calculation.
        long low = 1;
        long high = 2000000000L; // 2 * 10^9
        
        // Pre-calculate LCMs to save time inside the binary search loop
        long lcmAB = lcm(a, b);
        long lcmBC = lcm(b, c);
        long lcmAC = lcm(a, c);
        long lcmABC = lcm(lcmAB, c);
        
        while (low < high) {
            long mid = low + (high - low) / 2;
            
            // Count how many ugly numbers are <= mid
            if (countUgly(mid, a, b, c, lcmAB, lcmBC, lcmAC, lcmABC) >= n) {
                // If count is >= n, the answer is at 'mid' or to the left
                high = mid;
            } else {
                // If count is < n, we need more numbers, so search to the right
                low = mid + 1;
            }
        }
        
        return (int) low;
    }
    
    /**
     * Helper method to count how many numbers up to 'x' are divisible by a, b, or c.
     * Uses the Principle of Inclusion-Exclusion.
     */
    private long countUgly(long x, int a, int b, int c, long ab, long bc, long ac, long abc) {
        // Step 1: Add counts of multiples of a, b, and c
        // Step 2: Subtract counts of multiples of intersections (LCM)
        // Step 3: Add back count of multiples of the triple intersection
        return (x / a) + (x / b) + (x / c) 
             - (x / ab) - (x / bc) - (x / ac) 
             + (x / abc);
    }
    
    /**
     * Helper method to calculate Greatest Common Divisor (Euclidean algorithm)
     */
    private long gcd(long a, long b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
    
    /**
     * Helper method to calculate Least Common Multiple
     * Formula: (a * b) / gcd(a, b)
     * Note: We must divide first to prevent overflow before multiplication.
     */
    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}