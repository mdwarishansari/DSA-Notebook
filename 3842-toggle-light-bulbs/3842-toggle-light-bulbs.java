
import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        // Track the ON/OFF state of bulbs numbered 1 to 100.
        // Initially, all bulbs are OFF (false).
        boolean[] isOn = new boolean[101];

        // Process every bulb number in the input list.
        for (int bulb : bulbs) {

            // Toggle the current bulb:
            // OFF (false) becomes ON (true).
            // ON (true) becomes OFF (false).
            isOn[bulb] = !isOn[bulb];
        }

        // Store the bulb numbers that are ON.
        List<Integer> result = new ArrayList<>();

        // Traverse from 1 to 100 to maintain ascending order.
        for (int i = 1; i <= 100; i++) {

            // Add the bulb if its final state is ON.
            if (isOn[i]) {
                result.add(i);
            }
        }

        // Return all ON bulbs in ascending order.
        return result;
    }
}
