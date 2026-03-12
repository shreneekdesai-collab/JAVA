package Recursion;

import java.util.Scanner;

public class printnumber {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        funt(n);

    }
    static void funt(int n){
        if (n==0) {
            return;

        }
        System.out.println(n);
        funt(n-1);
    }
}
