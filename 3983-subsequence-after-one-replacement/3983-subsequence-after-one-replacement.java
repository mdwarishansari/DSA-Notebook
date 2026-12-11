class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        int INF = 1_000_000_000; // Represents an impossible match

        // Step 1: Precompute the earliest match for each prefix of s in t.
        // pre[i] stores the index in t where s[i] is matched, 
        // assuming s[0...i] matches as early as possible in t.
        int[] pre = new int[n];
        int curr = 0;
        for (int i = 0; i < n; i++) {
            while (curr < m && t.charAt(curr) != s.charAt(i)) {
                curr++;
            }
            if (curr < m) {
                pre[i] = curr;
                curr++; // Move past the matched character
            } else {
                pre[i] = INF; // Cannot match s[i]
            }
        }

        // If s is already a subsequence of t without any replacements, return true.
        if (pre[n - 1] != INF) {
            return true;
        }

        // Step 2: Precompute the latest match for each suffix of s in t.
        // suf[i] stores the index in t where s[i] is matched, 
        // assuming s[i...n-1] matches as late as possible in t.
        int[] suf = new int[n];
        curr = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (curr >= 0 && t.charAt(curr) != s.charAt(i)) {
                curr--;
            }
            if (curr >= 0) {
                suf[i] = curr;
                curr--; // Move before the matched character
            } else {
                suf[i] = -1; // Cannot match s[i]
            }
        }

        // Step 3: Try using exactly one replacement at each possible index k in s.
        for (int k = 0; k < n; k++) {
            // Match for the prefix s[0...k-1]
            int left = (k == 0) ? -1 : pre[k - 1];
            
            // Match for the suffix s[k+1...n-1]
            int right = (k == n - 1) ? m : suf[k + 1];

            // A valid replacement requires:
            // 1. The prefix is matchable (left != INF)
            // 2. The suffix is matchable (right != -1)
            // 3. There is at least one character in 't' between the matches for the replacement.
            if (left != INF && right != -1 && left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}