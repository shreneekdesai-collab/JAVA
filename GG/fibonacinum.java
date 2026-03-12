package GG;

import java.util.Scanner;

public class fibonacinum {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int sum=0;
         int fib[]=new int[n];

         if (n>0) fib[0]=0;
         if(n>1) fib[1]=1;
         for (int i=2;i<n;i++){
            fib[i]=fib[i-1]+fib[i-2];
         }
        for (int i = 0; i < n; i++) {
            System.out.println(fib[i]);
        }

    }
}
