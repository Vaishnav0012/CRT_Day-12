import java.util.*;

public class intersectionOfArray {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 2, 1};
        int[] arr2 = {2, 2};

        int[] result = intersection(arr1, arr2);

        System.out.println(Arrays.toString(result));
    }

    public static int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();

        for (int i : nums1) {
            set1.add(i);
        }

        for (int i : nums2) {
            if (set1.contains(i)) {
                set2.add(i);
            }
        }

        int[] arr = new int[set2.size()];
        int index = 0;

        for (int i : set2) {
            arr[index++] = i;
        }

        return arr;
    }
}