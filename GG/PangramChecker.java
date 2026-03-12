package GG;

import java.util.Scanner;

public class PangramChecker  {
    public static void main(String argu[]){
        Scanner in=new Scanner(System.in);
        String a=in.nextLine();

        System.out.println(ispan(a)?"yes":"no");

    }

public static boolean ispan(String a){
    a=a.toLowerCase();
    boolean present[]=new boolean[26];
    for (int i = 0; i < a.length(); i++) {
        char ch=a.charAt(i);
        if (ch>='a'&&ch<='z') {
            present[ch -'a']=true;
        }
    }
    for (int i = 0; i < 26; i++) {
            if (!present[i]) {
                return false; 
            }
        }


    return true;

}
}
