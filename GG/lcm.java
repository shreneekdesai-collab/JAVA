package GG;

import java.util.Scanner;

public class lcm {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int a=in.nextInt();
        int b=in.nextInt();
        int ans=1;
        int x= a*b;
        for (int i = 1; i <=x; i++) {
            if (i%a==0&&i%b==0) {
                ans=i;
                break;
            }
        }
        System.out.println(ans);
    }
}
