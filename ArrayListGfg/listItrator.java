package ArrayListGfg;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class listItrator {
    public static void main(String[] args) {
       List <Integer> lst=new ArrayList<>();
       lst.add(10);
       lst.add(20);
       lst.add(30);

    //    Previous

       ListIterator<Integer> lst1=lst.listIterator(lst.size());
       while (lst1.hasPrevious()) {
        System.out.println(lst1.previous());
       }
    //    next/forwording
    ListIterator<Integer> lst2=lst.listIterator();
    while (lst2.hasNext()) {
        System.out.println(lst2.next());
    }

    System.out.println(addelement(lst));
    }
    static List<Integer> addelement(List <Integer> l){
        ListIterator<Integer> l1=l.listIterator();
        while (l1.hasNext()) {
            l1.next();
        }
        l1.add(5);
        return l;
    }
}
