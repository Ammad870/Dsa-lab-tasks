
public class Main8 {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node first = null;

    // Insert at the beginning
    static void insertBeginning(int data) {
        Node newNode = new Node(data);

        newNode.next = first;
        first = newNode;
    }

    // Insert at the last
    static void insertLast(int data) {
        Node newNode = new Node(data);

        if (first == null) {
            first = newNode;
            return;
        }

        Node temp = first;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // Display linked list
    static void display() {
        Node temp = first;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        insertBeginning(20);
        insertBeginning(10);

        insertLast(30);
        insertLast(40);

        display();
    }
}
