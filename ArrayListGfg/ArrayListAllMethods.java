package ArrayListGfg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListAllMethods {
    public static void main(String[] args) {

        // 1️⃣ Create ArrayList
        ArrayList<Integer> list = new ArrayList<>();

        // 2️⃣ add(E e)
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println("After add(): " + list);

        // 3️⃣ add(int index, E element)
        list.add(1, 15);
        System.out.println("After add(index, element): " + list);

        // 4️⃣ get(int index)
        System.out.println("get(2): " + list.get(2));

        // 5️⃣ set(int index, E element)
        list.set(2, 25);
        System.out.println("After set(): " + list);

        // 6️⃣ remove(int index)
        list.remove(1);
        System.out.println("After remove(index): " + list);

        // 7️⃣ remove(Object o)
        list.remove(Integer.valueOf(25));
        System.out.println("After remove(object): " + list);

        // 8️⃣ size()
        System.out.println("Size: " + list.size());

        // 9️⃣ contains(Object o)
        System.out.println("Contains 10? " + list.contains(10));

        // 🔟 indexOf(Object o)
        System.out.println("Index of 10: " + list.indexOf(10));

        // 1️⃣1️⃣ isEmpty()
        System.out.println("Is Empty? " + list.isEmpty());

        // 1️⃣2️⃣ Iterator
        Iterator<Integer> it = list.iterator();
        System.out.print("Iterator: ");
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // 1️⃣3️⃣ ListIterator (forward & backward)
        ListIterator<Integer> lit = list.listIterator();
        System.out.print("ListIterator forward: ");
        while (lit.hasNext()) {
            System.out.print(lit.next() + " ");
        }
        System.out.println();

        System.out.print("ListIterator backward: ");
        while (lit.hasPrevious()) {
            System.out.print(lit.previous() + " ");
        }
        System.out.println();

        // 1️⃣4️⃣ addAll(Collection)
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(100);
        list2.add(200);

        list.addAll(list2);
        System.out.println("After addAll(): " + list);

        // 1️⃣5️⃣ removeAll(Collection)
        list.removeAll(list2);
        System.out.println("After removeAll(): " + list);

        // 1️⃣6️⃣ retainAll(Collection)
        ArrayList<Integer> list3 = new ArrayList<>();
        list3.add(10);

        list.retainAll(list3);
        System.out.println("After retainAll(): " + list);

        // 1️⃣7️⃣ clear()
        list.clear();
        System.out.println("After clear(): " + list);

        // 1️⃣8️⃣ ensureCapacity()
        ArrayList<Integer> list4 = new ArrayList<>();
        list4.ensureCapacity(20);
        System.out.println("ensureCapacity used");

        // 1️⃣9️⃣ trimToSize()
        list4.add(1);
        list4.add(2);
        list4.trimToSize();
        System.out.println("trimToSize used");

        // 2️⃣0️⃣ sort()
        ArrayList<Integer> list5 = new ArrayList<>();
        list5.add(3);
        list5.add(1);
        list5.add(2);

        Collections.sort(list5);
        System.out.println("After sort(): " + list5);
    }
}
