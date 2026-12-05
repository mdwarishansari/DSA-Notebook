class Solution {
    public int firstMatchingIndex(String s) {
        // Get the length of the string
        int n = s.length();
        
        // Iterate through the string starting from index 0
        // We only need to go up to n/2 because we are checking pairs from both ends.
        // If we go beyond the middle, we would just be re-checking the same pairs.
        for (int i = 0; i < n / 2; i++) {
            
            // Calculate the index from the end of the string.
            // For i = 0, it points to the last character (n - 1).
            // For i = 1, it points to the second to last character, etc.
            int j = n - 1 - i;
            
            // Check if the character at the current left index (i) 
            // matches the character at the corresponding right index (j).
            if (s.charAt(i) == s.charAt(j)) {
                // If they match, return i immediately because we are iterating
                // from smallest to largest, satisfying the "smallest index" requirement.
                return i;
            }
        }
        
        // Check the middle character for odd-length strings.
        // If n is odd, n/2 will be the exact middle index (e.g., n=5, middle is 2).
        // The loop above stops at n/2 (exclusive), so index 2 was not checked.
        // A middle character always matches itself.
        if (n % 2 != 0) {
            return n / 2;
        }
        
        // If the loop finishes and no pair matches (for even length), return -1.
        return -1;
    }
}