package mazeProbleme;


public class countPath {
    public static void main(String[] args) {
        System.out.println(count(3, 3));
    }

    static int count(int r, int c) {
        int[][] dp = new int[r + 1][c + 1];

        // Fill first row and first column with 1
        for (int i = 1; i <= r; i++) {
            dp[i][1] = 1;
        }
        for (int j = 1; j <= c; j++) {
            dp[1][j] = 1;
        }

        // Fill the rest
        for (int i = 2; i <= r; i++) {
            for (int j = 2; j <= c; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }

        return dp[r][c];
    }
}

