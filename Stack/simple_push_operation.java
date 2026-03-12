package Stack;

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.Scanner;

public class simple_push_operation {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        ArrayDeque<Integer> l=new ArrayDeque<>();
        int n=in.nextInt();
        for (int i = 0; i <n; i++) {
            l.push(in.nextInt());
        }
        System.out.println("Stack after push operation:");
        System.out.println(l);
        System.out.println(l.size());
    }
}
