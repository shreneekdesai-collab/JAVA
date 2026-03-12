package ArrayListGfg;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

public class userInputInLIst {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        List <Integer> lst=new ArrayList<>();

        System.out.println("enter the number of input:");
        int n=in.nextInt();
        for (int i = 0; i < n; i++) {
            lst.add(in.nextInt());
        }

        ListIterator<Integer> it=lst.listIterator();
        while (it.hasNext()) {
            it.next();
        }
        it.add(10);
        System.out.println(lst);

    }
}
