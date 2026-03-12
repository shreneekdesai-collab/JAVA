package GG;

import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        boolean prime=true;

        if (n<=1) {
            prime=false;
        }else{
            for (int i=2; i <=Math.sqrt(n); i++) {
                if (n%i==0) {
                    prime=false;
                    break;
                }
            }
            
        }
        System.out.println(prime?"yes":"no");


}
}
