package LinkList.single_linked_list;

import java.util.Scanner;

public class single_Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        single_list list = new single_list();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++){
            System.out.print("Enter value: ");
            int val = sc.nextInt();
            list.insertLast(val);
        }

        System.out.println("Linked List:");
        list.display();

        System.out.print("Enter value to insert at first: ");
        int first = sc.nextInt();
        list.insertFirst(first);
        list.display();

        System.out.println("Sum of all elements: " + list.sum());

        System.out.print("Enter value and index to insert: ");
        int val = sc.nextInt();
        int index = sc.nextInt();
        list.insert(val, index);
        list.display();

        System.out.println("Deleted first: " + list.deleteFirst());
        list.display();

        System.out.println("Deleted last: " + list.deleteLast());
        list.display();

        sc.close();
    }
}