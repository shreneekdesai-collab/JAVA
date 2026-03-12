package GG;

import java.util.Arrays;
import java.util.Scanner;

public class arraygg {
    public static void main(String arg[]){
        Scanner in =new Scanner(System.in);
        boolean issorted=false;

        int n=in.nextInt();

        int[]arr=new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=in.nextInt();
            if (arr[i]>arr[i+1]) {
                issorted=true;
                break;
            }

  
        }
        System.out.println(issorted);
    }
}
