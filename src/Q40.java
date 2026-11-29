import java.util.ArrayList;
import java.util.List;

public class Q40 {
    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        int[] freq = new int[51];

        for (int cand : candidates) {
            freq[cand]++;
        }

        List<List<Integer>> result = new ArrayList<>();
        backTracking(target, freq, 1, new ArrayList<>(), result);
        return result;
    }

    private static void backTracking(int target, int[] freq, int start, List<Integer> collect,
            List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(collect));
            return;
        }

        if (target < 0) {
            return;
        }

        for (int i = start; i < freq.length; i++) {
            if (freq[i] == 0) {
                continue;
            }

            collect.add(i);   
            freq[i]--;
            backTracking(target - i, freq, i, collect, result);
            freq[i]++;
            collect.remove(collect.size() - 1);
        }
    }
}
