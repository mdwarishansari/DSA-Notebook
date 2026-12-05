class Solution {
    public String resultingString(String s) {
        // We use a StringBuilder to simulate a stack.
        // This allows us to efficiently add characters to the end,
        // and remove them from the end in O(1) time.
        StringBuilder sb = new StringBuilder();
        
        // Iterate through each character in the input string
        for (char c : s.toCharArray()) {
            
            // Check if the stack is not empty
            if (sb.length() > 0) {
                // Get the last character added to our "stack"
                char top = sb.charAt(sb.length() - 1);
                
                // Calculate the absolute difference between the ASCII values
                // of the current character and the top character.
                int diff = Math.abs(c - top);
                
                // The characters are consecutive if:
                // 1. Their difference is exactly 1 (e.g., 'a' and 'b', 'c' and 'd')
                // 2. Their difference is exactly 25 (e.g., 'a' and 'z', since it's circular)
                if (diff == 1 || diff == 25) {
                    // If they are consecutive, we remove the top character from the stack.
                    // We do NOT add the current character, effectively removing both.
                    sb.deleteCharAt(sb.length() - 1);
                    
                    // Skip to the next character in the loop
                    continue; 
                }
            }
            
            // If the stack was empty, or if the current character and top character
            // are NOT consecutive, we add the current character to the stack.
            sb.append(c);
        }
        
        // Convert the final StringBuilder back to a String and return it.
        return sb.toString();
    }
}
