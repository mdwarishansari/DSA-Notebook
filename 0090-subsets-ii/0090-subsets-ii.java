
import java.util.*;

class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums); // Sort to bring duplicates together
        backtrack(nums, 0, new ArrayList<>());
        return ans;
    }

    void backtrack(int[] nums, int start, List<Integer> temp) {

        // Every current combination is a valid subset
        ans.add(new ArrayList<>(temp));

        for (int i = start; i < nums.length; i++) {

            // Skip duplicates at the same recursion level
            if (i > start && nums[i] == nums[i - 1])
                continue;

            // Include current element
            temp.add(nums[i]);

            // Explore remaining elements
            backtrack(nums, i + 1, temp);

            // Backtrack: remove last element
            temp.remove(temp.size() - 1);
        }
    }
}
