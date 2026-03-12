package binarysearch;

import java.util.Arrays;

public class searchinginsortedMatrix {

    public static void main(String[] args) {
        int[][] matrix = {
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {28, 29, 37, 49}
        };

        int target = 37;

        int[] result = search(matrix, target);
        System.out.println("Element found at: " + Arrays.toString(result));
    }

    // Binary search on a row between column start and end
    static int[] binarysearch(int[][] matrix, int x, int row, int cstart, int cend) {
        while (cstart <= cend) {
            int mid = (cstart + cend) / 2;
            if (matrix[row][mid] == x) {
                return new int[]{row, mid};
            }
            if (matrix[row][mid] < x) {
                cstart = mid + 1;
            } else {
                cend = mid - 1;
            }
        }
        return new int[]{-1, -1};
    }

    // Main method to search the target
    static int[] search(int[][] matrix, int x) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        // If there's only one row, just do binary search on that row
        if (rows == 1) {
            return binarysearch(matrix, x, 0, 0, cols - 1);
        }

        int rstart = 0;
        int rend = rows - 1;
        int cmid = cols / 2;

        // Run the loop until 2 rows are remaining
        while (rstart < (rend - 1)) {
            int mid = (rstart + rend) / 2;
            if (matrix[mid][cmid] == x) {
                return new int[]{mid, cmid};
            }

            if (matrix[mid][cmid] < x) {
                rstart = mid;
            } else {
                rend = mid;
            }
        }

        // Now we have 2 rows: rstart and rstart+1
        // Check 4 parts one by one

        // Check mid column of both rows
        if (matrix[rstart][cmid] == x) return new int[]{rstart, cmid};
        if (matrix[rstart + 1][cmid] == x) return new int[]{rstart + 1, cmid};

        // 1st part
        if (x <= matrix[rstart][cmid - 1]) {
            return binarysearch(matrix, x, rstart, 0, cmid - 1);
        }

        // 2nd part
        if (x >= matrix[rstart][cmid + 1] && x <= matrix[rstart][cols - 1]) {
            return binarysearch(matrix, x, rstart, cmid + 1, cols - 1);
        }

        // 3rd part
        if (x <= matrix[rstart + 1][cmid - 1]) {
            return binarysearch(matrix, x, rstart + 1, 0, cmid - 1);
        }

        // 4th part
        else {
            return binarysearch(matrix, x, rstart + 1, cmid + 1, cols - 1);
        }
    }
}
