
import java.util.*;

    public class twoSum {

        public static int[] twoSum(int[] nums, int target) {
            Map<Integer, Integer> map = new HashMap<>(); // stores number -> index
            for (int i = 0; i < nums.length; i++) {
                int complement = target - nums[i];
                if (map.containsKey(complement)) {
                    // return indices of the two numbers
                    return new int[]{complement, nums[i]};
                }
                map.put(nums[i], i);
            }
            return new int[]{-1, -1}; // return [-1, -1] if no solution
        }

        public static void main(String[] args) {
            int[] nums = {2, 7, 11, 15};
            int target = 9;
            int[] result = twoSum(nums, target);
            System.out.println("Indices: " + Arrays.toString(result));
        }
    }




