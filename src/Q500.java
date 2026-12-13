import java.util.ArrayList;

public class Q500 {
    public static String[] findWords(String[] words) {
        String first = "qwertyuiop";
        String second = "asdfghjkl";
        String third = "zxcvbnm";
        ArrayList<String> result = new ArrayList<>();

        for (String word : words) {
            if (isInRow(word, first) || isInRow(word, second) || isInRow(word, third)) {
                result.add(word);
            }
        }
        return result.toArray(new String[1]);
    }

    public static String[] findWords2(String[] words) {
        String[] keyboards = new String[] { "qwertyuiop", "asdfghjkl", "zxcvbnm" };
        int[] charRow = new int[26];

        for (int i = 0; i < keyboards.length; i++) {
            for (char ch : keyboards[i].toCharArray()) {
                charRow[ch - 'a'] = i;
            }
        }

        ArrayList<String> result = new ArrayList<>();
        for (String word : words) {
            String lowerCase = word.toLowerCase();
            int target = charRow[lowerCase.charAt(0) - 'a'];
            boolean inSameRow = true;

            for (int j = 1; j < lowerCase.length(); j++) {
                if (target != charRow[lowerCase.charAt(j) - 'a']) {
                    inSameRow = false;
                    break;
                }
            }

            if (inSameRow){
                result.add(word);
            }
        }
        return result.toArray(new String[0]);
    }

    private static boolean isInRow(String word, String keyboard) {
        for (char ch : word.toCharArray()) {
            char lower = Character.toLowerCase(ch);
            if (keyboard.indexOf(lower) == -1) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isInRow("zxcvbnzzm", "zxcvbnm"));
    }
}
