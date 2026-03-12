package sorting;

import java.util.Arrays;
import java.util.Scanner;

import GG.prime;

public class cyclicsort {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("enter the size:");
        int n=in.nextInt();

        int[]arr=new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=in.nextInt();
        }
        sort(arr);
        System.out.println(Arrays.toString((arr)));
        
        in.close();

        
    }
    public static void sort(int[] arr){
      int i=0;
      while (i<arr.length) {
        int correct=arr[i]-1;
        if (arr[i]!=arr[correct]) {
            swap(arr,i,correct);
        }else{
            i++;
        }   
      }
    }
    static void swap(int[] arr,int first,int second){
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;

    }
}
