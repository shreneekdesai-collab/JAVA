package LinkList.questions;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class josephproblem {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int k=in.nextInt();
        System.out.println(joseph(n, k));
        
    }
    static int joseph(int n, int k) {
    LinkedList<Integer> list = new LinkedList<>();

    // add people
    for (int i = 0; i < n; i++) {
        list.add(i);
    }

    Iterator<Integer> it = list.iterator();

    while (list.size() > 1) {
        // move k-1 steps
        for (int count = 1; count < k; count++) {
            if (!it.hasNext()) {
                it = list.iterator(); // circular move
            }
            it.next();
        }

        // remove k-th person
        if (!it.hasNext()) {
            it = list.iterator();
        }
        it.next();
        it.remove();
    }

    return list.getFirst();
}

    }

