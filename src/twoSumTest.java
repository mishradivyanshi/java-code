import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class twoSumTest {

    @Test
    void testTwoSumFound() {
        int[] nums = {2, 7, 111, 15};
        int target = 9;
        int[] result = twoSum.twoSum(nums, target);
        // Expecting 2 and 7 in some order
        assertTrue(Arrays.equals(result, new int[]{2, 7}) || Arrays.equals(result, new int[]{7, 2}));
    }

    @Test
    void testTwoSumNotFound() {
        int[] nums = {1, 2, 3, 4};
        int target = 10;
        int[] result = twoSum.twoSum(nums, target);
        assertArrayEquals(new int[]{-1, -1}, result);
    }

    @Test
    void testTwoSumNegativeNumbers() {
        int[] nums = {-3, 4, 2, 5};
        int target = 1;
        int[] result = twoSum.twoSum(nums, target);
        // -3 + 4 = 1
        assertTrue(Arrays.equals(result, new int[]{-3, 4}) || Arrays.equals(result, new int[]{4, -3}));
    }

    @Test
    void testTwoSumMultiplePairs() {
        int[] nums = {1, 3, 2, 4};
        int target = 5;
        int[] result = twoSum.twoSum(nums, target);
        // Either (1,4) or (3,2) is valid
        boolean valid = Arrays.equals(result, new int[]{1, 4}) ||
                Arrays.equals(result, new int[]{4, 1}) ||
                Arrays.equals(result, new int[]{3, 2}) ||
                Arrays.equals(result, new int[]{2, 3});
        assertTrue(valid);
    }

    @Test
    void testTwoSumEmptyArray() {
        int[] nums = {};
        int target = 5;
        int[] result = twoSum.twoSum(nums, target);
        assertArrayEquals(new int[]{-1, -1}, result);
    }
}
