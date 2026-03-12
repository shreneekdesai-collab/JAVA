package Recursion;

import java.util.Scanner;

public class sum_n_numbers {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        System.out.println(fun(n));

    }
    static int fun(int n){
        if (n==0) {
            return n;
        }
        return n+fun(n-1);
    }
}
