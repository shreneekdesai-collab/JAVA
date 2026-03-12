package sorting;

import java.util.Arrays;
import java.util.Scanner;

public class bubblesort {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.println("enter size :");
        int n = in.nextInt();

        int[]arr=new int[n];
        System.out.println("eneter the element:");
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }
        sort(arr);
        System.out.println(Arrays.toString(arr));
        
    }
    static void sort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 1; j < arr.length-i; j++) {
                if (arr[j]<arr[j-1]) {
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                
                }
                
            }
        }
       
        
    }
}
