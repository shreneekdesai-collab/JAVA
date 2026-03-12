package GG;

import java.util.Scanner;

public class factorial {

    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int res=1;

        for(int i=1;i<=n;i++){
            res=res*i;
        }
        System.out.println(res);
    }
}