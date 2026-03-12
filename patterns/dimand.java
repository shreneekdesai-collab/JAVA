package patterns;

import java.util.Scanner;

public class dimand {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int n=in.nextInt();
        for(int i=0;i<n;i++){
            for (int space = i; space <n; space++) {
                System.out.print(" ");
            }for (int j = 0; j < (i*2-1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = n; i >0; i--) {
            for (int space = n; space >i; space--) {
                System.out.print(" ");
            }for (int j = 0; j<(i*2-1); j++) {
                System.out.print("*");
            }System.out.println();
        }
    }
}
