public class Q504 {
    public String convertToBase7(int num) {
        StringBuilder sb = new StringBuilder();
        boolean isNegative = num < 0;
        num = Math.abs(num);

        while (num > 0) {
            int r = num % 7;
            num /= 7;

            sb.append(r);
        }

        if (isNegative) {
            sb.append("-");
        }

        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        Q504 q = new Q504();
        System.out.println(q.convertToBase7(100));
        System.out.println(q.convertToBase7(-7));
    }
}
