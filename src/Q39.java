import java.util.ArrayList;
import java.util.List;

public class Q39 {
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        helper(candidates, 0, target, new ArrayList<>(), result);
        return result;
    }

    private static void helper(int[] candidates, int start, int target, List<Integer> collect,
            List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(collect));
            return;
        }

        if (start >= candidates.length || target < 0) {
            return;
        }

        collect.add(candidates[start]);
        helper(candidates, start, target - candidates[start], collect, result);
        collect.remove(collect.size() - 1);
        helper(candidates, start + 1, target, collect, result);
    }
}
