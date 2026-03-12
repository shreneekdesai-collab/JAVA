package String;

import java.util.Scanner;

public class equalignorcase {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        String s=in.nextLine();
        String s2=in.nextLine();

        System.out.println(s.equalsIgnoreCase(s2)?"yes":"no");


    }
}
