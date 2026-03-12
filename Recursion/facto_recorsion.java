package Recursion;

import java.util.Scanner;

public class facto_recorsion {
    public static void main(String[] args) {
          Scanner in=new Scanner(System.in);
          int n=in.nextInt();
          
          System.out.println(fun(n));
    }
    static int fun(int n){
        if (n==0||n==1) {
            return 1;
        }
        return n*fun(n-1);
    }
}
