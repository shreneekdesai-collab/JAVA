package mazeProbleme;

public class printpath {

    public static void main(String[] args) {
        printPath("", 3, 3);
    }

    static void printPath(String path, int r, int c) {
        // base case: reached destination
        if (r == 1 && c == 1) {
            System.out.println(path);
            return;
        }

        // move down
        if (r > 1) {
            printPath(path + "D", r - 1, c);
        }

        // move right
        if (c > 1) {
            printPath(path + "R", r, c - 1);
        }
    }
}
