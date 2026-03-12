package LinkList.questions;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class DSINLINKLIST {
    LinkedList<Integer> list =new LinkedList<>();
    void add(int x){
        list.add(x);
    }
    void removeAndPrint(int x){
        Iterator<Integer> it=list.listIterator();
        while (it.hasNext()) {
            Integer n=(Integer)it.next();
            if (n.equals(x)) {
                it.remove();
            }else{
                System.out.print(n+" ");
            }
            // System.out.print();
        } 
    }

    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        DSINLINKLIST ds = new DSINLINKLIST();
        System.out.println("Sizem of List:");
        int n=in.nextInt();

        System.out.println("enter the element:");
        for (int i = 0; i <n; i++) {
            ds.add(in.nextInt());
        }
        System.out.println("enter number to remove:");
        int x=in.nextInt();
        ds.removeAndPrint(x);
        
    }
}
