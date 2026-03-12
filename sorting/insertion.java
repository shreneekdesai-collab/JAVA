package sorting;

import java.util.Arrays;
import java.util.Scanner;

public class insertion {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();

        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        } 
        Insertion(arr);
        System.out.println(Arrays.toString(arr));

    } 
    static void Insertion(int[] arr ){
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j>0;j--){
                if (arr[j]<arr[j-1]) {
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                    
                }else{
                    break;
                }

            }
        }
    }
    
}
