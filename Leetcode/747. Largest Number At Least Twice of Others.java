
import java.util.*;

class Solution {
    public int dominantIndex(int[] nums) {

        TreeSet<Integer> set = new TreeSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int largest = set.last();
        int secondLargest = set.lower(largest);

        if (largest >= 2 * secondLargest) {

            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == largest) {
                    return i;
                }
            }
        }

        return -1;
    }
}
