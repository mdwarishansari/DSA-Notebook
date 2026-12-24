
import java.util.*;

class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();

        // Sort to bring duplicate elements together
        Arrays.sort(nums);

        // Track which elements are already used
        boolean[] used = new boolean[nums.length];

        backtrack(nums, used, new ArrayList<>(), ans);

        return ans;
    }

    void backtrack(int[] nums, boolean[] used,
                   List<Integer> temp, List<List<Integer>> ans) {

        // If permutation contains all elements, save it
        if (temp.size() == nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            // Skip already used elements
            if (used[i]) continue;

            // Skip duplicate elements at the same level
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1])
                continue;

            // Choose the current element
            used[i] = true;
            temp.add(nums[i]);

            // Explore remaining possibilities
            backtrack(nums, used, temp, ans);

            // Backtrack: undo the choice
            temp.remove(temp.size() - 1);
            used[i] = false;
        }
    }
}
