package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class QueueOperations {
    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        // 1️⃣ add() - inserts element (throws exception if fails)
        q.add(10);
        q.add(20);
        System.out.println("After add(): " + q);

        // 2️⃣ offer() - inserts element (safe version)
        q.offer(30);
        System.out.println("After offer(): " + q);

        // 3️⃣ peek() - shows front element (does NOT remove)
        System.out.println("peek(): " + q.peek());
        System.out.println("Queue after peek(): " + q);

        // 4️⃣ remove() - removes front element (throws exception if empty)
        System.out.println("remove(): " + q.remove());
        System.out.println("Queue after remove(): " + q);

        // 5️⃣ poll() - removes front element (returns null if empty)
        System.out.println("poll(): " + q.poll());
        System.out.println("Queue after poll(): " + q);

    }
}

