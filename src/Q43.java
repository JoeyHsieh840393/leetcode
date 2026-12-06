import java.util.Arrays;

public class Q43 {
    public static String multipy(String num1, String num2) {
        char[] product = new char[num1.length() + num2.length()];
        char[] longNum, shortNum;

        if (num1.length() > num2.length()) {
            longNum = num1.toCharArray();
            shortNum = num2.toCharArray();
        } else {
            longNum = num2.toCharArray();
            shortNum = num1.toCharArray();
        }

        Arrays.fill(product, '0');

        for (int i = shortNum.length - 1; i >= 0; i--) {
            for (int j = longNum.length - 1; j >= 0; j--) {
                int p = (shortNum[i] - '0') * (longNum[j] - '0') + (product[i + j + 1] - '0');

                product[i + j] += (p / 10);
                product[i + j + 1] = (char) (p % 10 + '0');
            }
        }

        int index2 = product.length - 1;
        for (int k = 0; k < product.length; k++) {
            if (product[k] != '0') {
                index2 = k;
                break;
            }
        }
        return new String(Arrays.copyOfRange(product, index2, product.length));
    }

    public static void main(String[] args) {
        System.out.println(multipy("123", "456"));
    }
}
