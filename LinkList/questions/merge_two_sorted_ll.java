package LinkList.questions;

public class merge_two_sorted_ll {

    private Node head;
    private Node tail;
    private int size;

    public merge_two_sorted_ll(){
        this.size = 0;
    }

    private class Node{
        private int value;
        private Node next;

        public Node(int value){
            this.value = value;
        }
    }

    // Insert at END (important for sorted list)
    public void insertLast(int val){
        Node node = new Node(val);

        if(head == null){
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    public void display(){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }

    // Make merge STATIC
    public static merge_two_sorted_ll merge(merge_two_sorted_ll l1, merge_two_sorted_ll l2){

        Node f = l1.head;
        Node s = l2.head;

        merge_two_sorted_ll ans = new merge_two_sorted_ll();

        while (f != null && s != null) {
            if (f.value < s.value) {
                ans.insertLast(f.value);
                f = f.next;
            } else {
                ans.insertLast(s.value);
                s = s.next;
            }
        }

        while (f != null) {
            ans.insertLast(f.value);
            f = f.next;
        }

        while (s != null) {
            ans.insertLast(s.value);
            s = s.next;
        }

        return ans;
    }

    public static void main(String[] args) {

        merge_two_sorted_ll l1 = new merge_two_sorted_ll();
        l1.insertLast(1);
        l1.insertLast(3);
        l1.insertLast(4);
        l1.display();

        merge_two_sorted_ll l2 = new merge_two_sorted_ll();
        l2.insertLast(2);
        l2.insertLast(5);
        l2.insertLast(6);
        l2.display();

        merge_two_sorted_ll ans = merge(l1, l2);
        ans.display();
    }
}