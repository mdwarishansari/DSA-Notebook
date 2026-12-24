
import java.util.*;

class Solution {
    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();

        // Track elements already used
        boolean[] used = new boolean[nums.length];

        // Start generating permutations
        backtrack(nums, used, new ArrayList<>(), ans);

        return ans;
    }

    void backtrack(int[] nums, boolean[] used,
                   List<Integer> temp, List<List<Integer>> ans) {

        // If all elements are selected, save the permutation
        if (temp.size() == nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        // Try every unused element
        for (int i = 0; i < nums.length; i++) {

            if (used[i]) continue;

            // Choose the current element
            used[i] = true;
            temp.add(nums[i]);

            // Generate the remaining permutations
            backtrack(nums, used, temp, ans);

            // Backtrack: undo the previous choice
            temp.remove(temp.size() - 1);
            used[i] = false;
        }
    }
}
