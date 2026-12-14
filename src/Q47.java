import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q47 {
    public static List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<List<Integer>>();
        permuteUnique(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private static void permuteUnique(int[] nums, boolean[] usedIndices, List<Integer> collect,
            List<List<Integer>> result) {
        if (collect.size() == nums.length) {
            result.add(new ArrayList<>(collect));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (usedIndices[i]) {
                continue;
            }

            if (i > 0 && nums[i - 1] == nums[i] && !usedIndices[i - 1]) {
                continue;
            }

            collect.add(nums[i]);
            usedIndices[i] = true;
            permuteUnique(nums, usedIndices, collect, result);
            collect.remove(collect.size() - 1);
            usedIndices[i] = false;
        }
    }

    public static void main(String[] args) {
        System.out.println(permuteUnique(new int[] { 2, 1, 2 }));
    }
}

