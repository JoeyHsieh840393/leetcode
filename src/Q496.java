import java.util.HashMap;
import java.util.Map;

public class Q496 {
    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                if (nums2[j] == nums1[i]) {
                    int nextGreater = -1;
                    for (int k = j + 1; k < nums2.length; k++) {
                        if (nums2[k] > nums2[j]) {
                            nextGreater = nums2[k];
                            break;
                        }
                    }
                    result[i] = nextGreater;
                    break;
                }
            }
        }
        return result;
    }

    public static int[] nextGreaterElement2(int[] nums1, int[] nums2) {
        int[] stack = new int[nums2.length];
        int top = -1;
        Map<Integer, Integer> map = new HashMap<>();
        int[] result = new int[nums1.length];

        for (int i = nums2.length - 1; i >= 0; i--) {
            while (top != -1 && nums2[i] >= stack[top]) {
                stack[top--] = 0;
            }

            if (top == -1) {
                map.put(nums2[i], -1);
            } else {
                map.put(nums2[i], stack[top]);
            }
            stack[++top] = nums2[i];
        }

        for (int j = 0; j < nums1.length; j++) {
            result[j] = map.get(nums1[j]);
        }

        return result;
    }


}
