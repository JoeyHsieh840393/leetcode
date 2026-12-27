import java.util.Arrays;
import java.util.HashMap;

public class Q506 {
    public String[] findRelativeRanks(int[] score) {
        String[] result = new String[score.length];
        int[] scoreCopy = Arrays.copyOf(score, score.length);

        Arrays.sort(scoreCopy);
        HashMap<Integer, String> map = new HashMap<>();

        for (int i = scoreCopy.length - 1; i >= 0; i--) {
            int num = scoreCopy.length - i;
            String rank = null;
            switch (num) {
                case 1:
                    rank = "Gold Medal";
                    break;
                case 2:
                    rank = "Silver Medal";
                    break;
                case 3:
                    rank = "Bronze Medal";
                    break;
                default:
                    rank = String.valueOf(num);
                    break;
            }
            map.put(scoreCopy[i], rank);
        }

        for (int j = 0; j < scoreCopy.length; j++) {
            result[j] = map.get(score[j]);
        }

        return result;
    }

    public String[] findRelativeRanks2(int[] score) {
        String[] result = new String[score.length];
        int[][] arr = new int[score.length][2];

        for (int i = 0; i < score.length; i++) {
            arr[i][0] = score[i];
            arr[i][1] = i;
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        for (int j = arr.length - 1; j >= 0; j--) {
            int originIndex = arr[j][1];
            int rank = arr.length - j;

            switch (rank) {
                case 1:
                    result[originIndex] = "Gold Medal";
                    break;
                case 2:
                    result[originIndex] = "Silver Medal";
                    break;
                case 3:
                    result[originIndex] = "Bronze Medal";
                    break;
                default:
                    result[originIndex] = String.valueOf(rank);
                    break;
            }

        }
        return result;
    }

    public static void main(String[] args) {
        Q506 q = new Q506();

        int[] score = new int[] { 5, 4, 3, 2, 1 };
        String[] arr = q.findRelativeRanks2(score);
        System.out.println(Arrays.toString(arr));
    }
}
