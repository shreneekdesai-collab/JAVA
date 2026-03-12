package linearserch;

import java.util.Scanner;

public class synatx {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("eneter the size");
        int n=in.nextInt();
        System.out.println("eneter the target");
        int t=in.nextInt();

        int[]arr=new int[n];

        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }
        System.out.println(present(arr, t));
       

        
    }
    static boolean present(int[] arr,int t){
       
       for (int i = 0; i < arr.length; i++) {
         if(t==arr[i]){
            return true;
         }
       }
       return false;


    }

    
}

