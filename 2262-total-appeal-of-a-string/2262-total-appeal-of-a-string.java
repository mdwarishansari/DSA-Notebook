class Solution {
    public long appealSum(String s) {
        long ans = 0, sum = 0;
        int[] last = new int[26];
        Arrays.fill(last, -1); // Initialize to -1 for unseen characters

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            
            // Correct calculation: i - previousIndex (or -1 if unseen)
            sum += i - last[c];
            
            // Update last occurrence to the current index (0-based)
            last[c] = i;
            
            // Add the appeal of all substrings ending at i
            ans += sum;
        }
        return ans;
    }
}