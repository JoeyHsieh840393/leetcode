public class Q495 {
    public static int findPoisonedDuration(int[] timeSeries, int duration) {
        int poisonedTimes = duration;
        for (int i = 0; i < timeSeries.length - 1; i++) {
            int intervalTime = timeSeries[i + 1] - timeSeries[i];
            poisonedTimes += Math.min(intervalTime, duration);
        }
        return poisonedTimes;
    }
}
