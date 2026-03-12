package Recursion;

import java.util.Scanner;

public class reverseOfdigit {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        System.out.println(revers(n, 0));
    }

    static int revers(int n, int sum) {
        if (n == 0) {
            return sum;
        }
        int rem = n % 10;
        return revers(n / 10, sum * 10 + rem);
    }
}
