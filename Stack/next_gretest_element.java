package Stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class next_gretest_element {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the size :");
        int n=in.nextInt();

        int [] a=new int[n];
        for (int i = 0; i < n; i++) {
            a[i]=in.nextInt();
        }

        find(a);
    }
    
    static void find(int[] n){

    Deque<Integer> s = new ArrayDeque<>();
    int[] result = new int[n.length];

    for (int i = n.length - 1; i >= 0; i--) {

        while (!s.isEmpty() && s.peek() <= n[i]) {
            s.pop();
        }

        if (s.isEmpty()) {
            result[i] = -1;
        } else {
            result[i] = s.peek();
        }
        
        s.push(n[i]);
    }

    for (int val : result) {
        System.out.print(val + " ");
    }
}

}
