package sorting;

import java.util.Arrays;
import java.util.Scanner;

public class MergeSort {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }

        int[] sorted = merge(arr);
        System.out.println(Arrays.toString(sorted));
    }

    static int[] merge(int[] arr) {
        if (arr.length == 1) {
            return arr;
        }

        int mid = arr.length / 2;

        int[] left = merge(Arrays.copyOfRange(arr, 0, mid));
        int[] right = merge(Arrays.copyOfRange(arr, mid, arr.length));

        return mergeArrays(left, right);
    }

    static int[] mergeArrays(int[] one, int[] two) {
        int[] mix = new int[one.length + two.length];

        int i = 0, j = 0, k = 0;

        while (i < one.length && j < two.length) {
            if (one[i] < two[j]) {
                mix[k++] = one[i++];
            } else {
                mix[k++] = two[j++];
            }
        }

        while (i < one.length) {
            mix[k++] = one[i++];
        }

        while (j < two.length) {
            mix[k++] = two[j++];
        }

        return mix;
    }
}
