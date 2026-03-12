package binarysearch;
import java.util.Arrays;

public class searching2D {
    public static void main(String[] args) {
        int[][] arr = {
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {28, 29, 37, 49}
        };
        System.out.println(Arrays.toString(search(arr, 40)));  // Output: [2, 2]
    }

    static int[] search(int[][] matrix, int x) {
        int i = 0;
        int j = matrix[0].length - 1;  // Fix: use matrix[0].length for number of columns

        while (i < matrix.length && j >= 0) {
            if (matrix[i][j] == x) {
                return new int[]{i, j};
            }
            if (matrix[i][j] < x) {
                i++; // move down
            } else {
                j--; // move left
            }
        }

        return new int[]{-1, -1}; // not found
    }
}

