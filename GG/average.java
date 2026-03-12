package GG;

import java.util.Scanner;

public class average {
    public static void main(String[] args) {
         Scanner in=new Scanner(System.in);
        int n=in.nextInt();

        int []arr=new int[n];
        int sum=0;

        for (int i = 0; i < arr.length; i++) {
            arr[i]=in.nextInt();

            sum=arr[i]+sum;
        }
        System.out.println(sum/n);
    }
}
