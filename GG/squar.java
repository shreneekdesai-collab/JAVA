package GG;

import java.util.Scanner;

public class squar {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*"); // Use print instead of println for same line
            }
            System.out.println(); // New line after each row
        }
    }
}