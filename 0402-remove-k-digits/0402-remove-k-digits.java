class Solution {
    public String removeKdigits(String num, int k) {

        // Use StringBuilder as a stack to store selected digits.
        StringBuilder stack = new StringBuilder();

        // Traverse each digit in the input string.
        for (int i = 0; i < num.length(); i++) {
            char digit = num.charAt(i);

            // Remove larger previous digits to make the number smaller.
            while (k > 0 && stack.length() > 0
                    && stack.charAt(stack.length() - 1) > digit) {

                stack.deleteCharAt(stack.length() - 1);
                k--;
            }

            // Add the current digit to the stack.
            stack.append(digit);
        }

        // If removals remain, remove digits from the end.
        while (k > 0 && stack.length() > 0) {
            stack.deleteCharAt(stack.length() - 1);
            k--;
        }

        // Skip leading zeros.
        int start = 0;
        while (start < stack.length() && stack.charAt(start) == '0') {
            start++;
        }

        // Return "0" if no non-zero digits remain.
        if (start == stack.length()) {
            return "0";
        }

        // Return the smallest number without leading zeros.
        return stack.substring(start);
    }
}