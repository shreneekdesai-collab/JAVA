package binarysearch;
import java.util.Arrays;

public class searchingInsimplematyrixByconvertinginto1darr{

    public static void main(String[] args) {
        // 2D array (matrix)
        int[][] arr = {
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {28, 29, 37, 49}
        };

        int x = 25;  // Number we want to search

        // Convert matrix to 1D array
        int[] flat = convertTo1D(arr);
        System.out.println("1D array: " + Arrays.toString(flat));

        // Search the number
        int index = binarySearch(flat, x);

        // Show result
        if (index != -1) {
            System.out.println("Number " + x + " found at index " + index);
        } else {
            System.out.println("Number " + x + " not found.");
        }
    }

    // Converts 2D array to 1D array
    static int[] convertTo1D(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] flat = new int[rows * cols];
        int idx = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                flat[idx] = matrix[i][j];
                idx++;
            }
        }

        return flat;
    }

    // Simple binary search
    static int binarySearch(int[] arr, int x) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = (start + end) / 2;

            if (x < arr[mid]) {
                end = mid - 1;
            } else if (x > arr[mid]) {
                start = mid + 1;
            } else {
                return mid;  // Found
            }
        }

        return -1;  // Not found
    }
}


