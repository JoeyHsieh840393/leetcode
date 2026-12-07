public class Q43 {
    public static String multipy(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        int[] product = new int[num1.length() + num2.length()];
        char[] multiplicand = num1.toCharArray(), multiplier = num2.toCharArray();

        for (int i = multiplicand.length - 1; i >= 0; i--) {
            for (int j = multiplier.length - 1; j >= 0; j--) {
                product[i + j + 1] += (multiplicand[i] - '0') * (multiplier[j] - '0');
            }
        }

        for (int k = product.length - 1; k > 0; k--) {
            product[k - 1] += product[k] / 10;
            product[k] = product[k] % 10;
        }

        StringBuilder sb = new  StringBuilder(product.length);

        for (int k = (product[0] == 0 ? 1 : 0); k < product.length; k++) {
            sb.append(product[k]);
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(multipy("123", "456"));
    }
}
