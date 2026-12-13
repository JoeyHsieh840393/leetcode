import java.util.ArrayList;
import java.util.List;

public class Q46 {
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        permute(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    public static List<List<Integer>> permute3(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        permute3(nums, 0, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private static void permute(int[] nums, boolean[] usedIndices, List<Integer> collect, List<List<Integer>> result) {
        if (collect.size() == nums.length) {
            result.add(new ArrayList<>(collect));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (usedIndices[i]) {
                continue;
            }
            collect.add(nums[i]);
            usedIndices[i] = true;
            permute(nums, usedIndices, collect, result);
            collect.remove(collect.size() - 1);
            usedIndices[i] = false;
        }
    }

    private static void permute3(int[] nums, int start, boolean[] usedIndices, List<Integer> collect,
            List<List<Integer>> result) {
        if (collect.size() == nums.length) {
            result.add(new ArrayList<>(collect));
            return;
        }

        if (start >= nums.length) {
            return;
        }

        if (usedIndices[start]) {
            permute3(nums, start + 1, usedIndices, collect, result);
            return;
        }

        collect.add(nums[start]);
        usedIndices[start] = true;
        permute3(nums, 0, usedIndices, collect, result);
        collect.remove(collect.size() - 1);
        usedIndices[start] = false;
        permute3(nums, start + 1, usedIndices, collect, result);
    }

    public static List<List<Integer>> permute2(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, result);
        return result;

    }

    private static void backtrack(int[] nums, int start, List<List<Integer>> result) {
        if (start == nums.length) {
            List<Integer> subResult = new ArrayList<>();
            for (int num : nums) {
                subResult.add(num);
            }
            result.add(subResult);
            return;
        }

        for (int i = start; i < nums.length; i++) {
            swap(nums, i, start);
            backtrack(nums, start + 1, result);
            swap(nums, i, start);
        }
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        int[] nums = new int[] { 1, 2, 3 };
        System.out.println(permute3(nums));
    }
}
