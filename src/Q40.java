import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q40 {
    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backTracking(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backTracking(int[] candidates, int target, int start, List<Integer> collect,
            List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(collect));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            if (candidates[i] > target) {
                break;
            }
            collect.add(candidates[i]);
            backTracking(candidates, target - candidates[i], i + 1, collect, result);
            collect.remove(collect.size() - 1);
        }
    }
}
