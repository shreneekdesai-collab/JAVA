package Queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class reverse_the_items_of_first_k_elements {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);

        Queue<Integer> q=new LinkedList<>();
        int n=in.nextInt();


        for (int i = 0; i < n; i++) {
            q.add(in.nextInt());
        }
        System.out.println("eneter the k:");
        int k=in.nextInt();
       find(q,k);
       System.out.print(q+" ");

    }
    static void find(Queue<Integer> q,int k){
        Deque<Integer>s= new ArrayDeque<>();
        if (k<=0||k>q.size()) {
            return;
        }

        
        for (int i = 0; i < k; i++) {
            s.push(q.poll());
        }

        while (!s.isEmpty()) {
            q.offer(s.pop());
        }
        for (int i = 0; i < q.size()-k; i++) {
            q.offer(q.poll());
        }
    }
}
