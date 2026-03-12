package GG;

import java.util.Scanner;

public class findingPattrn {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        String world=in.nextLine();
        String find=in.nextLine();

        int pos=world.indexOf(find);
        while(pos>=0){
            System.out.println(pos+" ");
            pos=world.indexOf(find,pos+find.length());

        }
    }
}
