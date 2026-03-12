package GG;

import java.util.Scanner;

public class distinct {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int count=0;
        int n=in.nextInt();
    

        int []arr=new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=in.nextInt();
            boolean isDist=true;
            for(int j=i-1;j>=0;j--){
                if (arr[i]==arr[j]) {
                    isDist=false;
                    break;
                }
            }
            if (isDist) {
                count++;
            }
        }
        System.out.println(count);
        

    }
}
