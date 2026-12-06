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

        int carry = 0;
        int productStart = product.length - 1;
        int index = product.length - 1;
        for (int i = shortNum.length - 1; i >= 0; i--) {
            for (int j = longNum.length - 1; j >= 0; j--) {
                int p = (shortNum[i] - '0') * (longNum[j] - '0') + (product[index] - '0') + carry;

                carry = p / 10;
                p %= 10;

                product[index] = (char) (p + '0');
                index--;
            }
            index = --productStart;
        }

        if (carry > 0) {
            product[0] = (char) (carry + '0');
        }

        return new String(product);
    }

    public static void main(String[] args) {
        System.out.println(multipy("99", "99")); 
    }
}
