package LinkList.questions;

public class remove_duplicates_from_ll {

    private Node head;
    private Node tail;
    private int size;

    public remove_duplicates_from_ll(){
        this.size = 0;
    }

    public void insert(int val){
        Node node = new Node(val);
        node.next = head;
        head = node;

        if(tail == null){
            tail = head;
        }
        size++;
    }

    public void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }

    public void duplicate(){
        Node node = head;

        while(node != null && node.next != null){
            if(node.value == node.next.value){
                node.next = node.next.next;
                size--;
            } else {
                node = node.next;
            }
        }
        tail = node;
    }

    private class Node{
        private int value;
        private Node next;

        public Node(int value){
            this.value = value;
        }
    }

    public static void main(String[] args) {
        remove_duplicates_from_ll r = new remove_duplicates_from_ll();

        r.insert(1);
        r.insert(1);
        r.insert(2);
        r.insert(3);
        r.insert(3);

        r.display();
        r.duplicate();
        r.display();
    }
}