import java.util.Arrays;

class Solution {
    public int findFinalValue(int[] nums, int original) {

        Arrays.sort(nums);

        boolean found = true;

        while (found) {

            int low = 0;
            int high = nums.length - 1;

            found = false;

            while (low <= high) {

                int mid = low + (high - low) / 2;

                if (nums[mid] == original) {
                    found = true;
                    break;
                }
                else if (nums[mid] < original) {
                    low = mid + 1;
                }
                else {
                    high = mid - 1;
                }
            }

            if (found) {
                original = original * 2;
            }
        }

        return original;
    }
}
