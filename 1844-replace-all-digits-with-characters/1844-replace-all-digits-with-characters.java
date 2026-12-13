class Solution {
    public String replaceDigits(String s) {
        // Convert the string to a character array for easy modification
        char[] chars = s.toCharArray();
        
        // Iterate over the odd indices
        for (int i = 1; i < chars.length; i += 2) {
            // chars[i] is the digit, chars[i-1] is the preceding letter
            // (chars[i] - '0') converts the character digit to its integer value
            chars[i] = (char) (chars[i - 1] + (chars[i] - '0'));
        }
        
        // Convert the character array back to a string
        return new String(chars);
    }
}