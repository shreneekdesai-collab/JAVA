package GG;

import java.util.Scanner;

public class asach {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();

        int [][] arr=new int[n][];
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                arr[i][j]=i;
                System.out.println(arr[i][j]);
            }

        }
    }
}
