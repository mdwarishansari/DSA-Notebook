
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();

        // Sort to handle duplicate combinations and enable pruning
        Arrays.sort(candidates);

        solve(0, target, candidates, new ArrayList<>(), ans);

        return ans;
    }

    void solve(int start, int target, int[] a,
               List<Integer> temp, List<List<Integer>> ans) {

        // Target reached: store the current combination
        if (target == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = start; i < a.length; i++) {

            // Skip duplicates at the same recursion level
            if (i > start && a[i] == a[i - 1]) continue;

            // No need to check larger elements
            if (a[i] > target) break;

            // Choose current element
            temp.add(a[i]);

            // Move to i + 1 because each element can be used only once
            solve(i + 1, target - a[i], a, temp, ans);

            // Backtrack: remove the last chosen element
            temp.remove(temp.size() - 1);
        }
    }
}
