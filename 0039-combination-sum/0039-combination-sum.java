
import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();

        // Start backtracking from index 0
        solve(candidates, target, 0, new ArrayList<>(), ans);

        return ans;
    }

    void solve(int[] a, int t, int i, List<Integer> temp,
               List<List<Integer>> ans) {

        // Target reached: store the valid combination
        if (t == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        // No more candidates or target exceeded
        if (t < 0 || i == a.length) return;

        // Choice 1: Include current candidate
        temp.add(a[i]);

        // Same index allows unlimited reuse
        solve(a, t - a[i], i, temp, ans);

        // Backtrack: remove the last added element
        temp.remove(temp.size() - 1);

        // Choice 2: Skip current candidate
        solve(a, t, i + 1, temp, ans);
    }
}
