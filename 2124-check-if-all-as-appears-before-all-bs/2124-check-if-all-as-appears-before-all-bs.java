class Solution {
    /**
     * Checks if every 'a' appears before every 'b' in the given string.
     *
     * @param s A string consisting only of characters 'a' and 'b'.
     * @return true if all 'a's precede all 'b's, false otherwise.
     */
    public boolean checkString(String s) {
        // Flag to track if we have encountered the first 'b'
        boolean seenB = false;

        // Iterate through each character in the string
        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);

            if (currentChar == 'b') {
                // Once we see a 'b', no 'a' should appear after this point
                seenB = true;
            } else if (currentChar == 'a' && seenB) {
                // If we encounter an 'a' after already seeing a 'b', 
                // the condition is violated
                return false;
            }
        }

        // If the loop finishes without violations, all 'a's appeared before 'b's
        return true;
    }
}