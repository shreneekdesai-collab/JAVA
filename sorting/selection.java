package sorting;

import java.util.Arrays;
import java.util.Scanner;

public class selection {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("eneter size:");
        int n=in.nextInt();

        int[] arr=new int[n] ;
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }
     static void sort(int[]arr){
        for (int i = 0; i < arr.length; i++) {
            // find the maximum inteam in arra and swap in coreect order
            int last=arr.length-i-1;
            int maxIdx=getmax(arr,0,last);
            swap(arr,maxIdx,last);
        }
    }
    static void swap(int[] arr,int first,int second){
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;

    }
     static int getmax(int[]arr,int start,int end){
        int max=start;

        for (int i = start; i <=end; i++) {
            if(arr[max]<arr[i]){
                max=i;

            }
        }
        return max;


    }
}
