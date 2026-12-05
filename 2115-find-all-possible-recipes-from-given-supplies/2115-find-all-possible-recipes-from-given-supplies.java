import java.util.*;

class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        // 1. Initialize the set of available supplies for O(1) lookups
        Set<String> available = new HashSet<>(Arrays.asList(supplies));
        
        // 2. Use a list to track recipes we have successfully made
        List<String> result = new ArrayList<>();
        
        // 3. Keep track of recipes we haven't been able to make yet
        // We start by considering all recipes as unmakeable
        Set<Integer> unmakeable = new HashSet<>();
        for (int i = 0; i < recipes.length; i++) {
            unmakeable.add(i);
        }
        
        // 4. Iterate until we stop making progress
        // We might need multiple passes because making one recipe might unlock another.
        // For example: Recipe A needs Recipe B, and Recipe B needs basic supplies.
        // In the first pass, we make B. In the next pass, we can use B to make A.
        boolean madeProgress = true;
        
        while (madeProgress) {
            madeProgress = false;
            
            // Create an iterator to safely remove items from the set while iterating
            Iterator<Integer> it = unmakeable.iterator();
            
            while (it.hasNext()) {
                int i = it.next();
                String recipeName = recipes[i];
                List<String> recipeIngredients = ingredients.get(i);
                
                boolean canMake = true;
                
                // Check if we have all ingredients for this recipe
                for (String ingredient : recipeIngredients) {
                    if (!available.contains(ingredient)) {
                        canMake = false;
                        break; // Stop checking this recipe if one ingredient is missing
                    }
                }
                
                // If we have everything, we can make it!
                if (canMake) {
                    result.add(recipeName);     // Add to our final answer
                    available.add(recipeName);  // The new recipe becomes an available ingredient for others
                    it.remove();                // Remove from the unmakeable list
                    madeProgress = true;        // Flag that we learned something new this pass
                }
            }
        }
        
        return result;
    }
}