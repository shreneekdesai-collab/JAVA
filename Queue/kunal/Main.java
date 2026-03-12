

package Queue.kunal;

public class Main {

    public static void main(String[] args) throws Exception {

        CustomQueue queue = new CustomQueue(5);

        queue.insert(10);
        queue.insert(20);
        queue.insert(30);
        queue.insert(40);

        System.out.println("Queue elements:");
        queue.display();

        System.out.println("Removed element: " + queue.remove());

        System.out.println("Front element: " + queue.front());

        System.out.println("Queue after removal:");
        queue.display();
    }
}