import java.util.ArrayList;
import java.util.List;

public class Q40 {
    public static List<List<Integer>> combinationSum2(int[] candidate, int target) {
        int[] freq = new int[51];

        for (int cand : candidate) {
            freq[cand]++;
        }

        List<List<Integer>> result = new ArrayList<>();
        backTracking(candidate, target, freq, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backTracking(int[] candidate, int target, int[] freq, int start, List<Integer> collect,
            List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(collect));
            return;
        }

        if (target < 0) {
            return;
        }

        for (int i = start; i < candidate.length; i++) {
            if (freq[candidate[i]] == 0) {
                continue;
            }

            collect.add(candidate[i]);   
            freq[candidate[i]]--;
            backTracking(candidate, target, freq, i, collect, result);
            freq[candidate[i]]++;
            collect.remove(collect.size() - 1);
        }
    }
}
