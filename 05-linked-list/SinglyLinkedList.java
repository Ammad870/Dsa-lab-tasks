public class SinglyLinkedList {

    static class Node {
        int data;
        Node next;
    }

    Node first = null;

    // Insert at beginning
    public void insertAtBeginning(int value) {
        Node newNode = new Node();
        newNode.data = value;

        newNode.next = first;
        first = newNode;
    }

    // Insert at last
    public void insertAtLast(int data) {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;

        if (first == null) {
            first = newNode;
            return;
        }

        Node currentNode = first;

        while (currentNode.next != null) {
            currentNode = currentNode.next;
        }

        currentNode.next = newNode;
    }

    // Insert at a given index
    public void insertAtMiddle(int data, int index) {
        if (index < 0) {
            System.out.println("Invalid index");
            return;
        }

        if (index == 0) {
            insertAtBeginning(data);
            return;
        }

        Node newNode = new Node();
        newNode.data = data;

        Node currentNode = first;

        for (int i = 0; i < index - 1; i++) {
            if (currentNode == null) {
                System.out.println("Invalid index");
                return;
            }

            currentNode = currentNode.next;
        }

        if (currentNode == null) {
            System.out.println("Invalid index");
            return;
        }

        newNode.next = currentNode.next;
        currentNode.next = newNode;
    }

    // Display linked list
    public void display() {
        Node currentNode = first;

        while (currentNode != null) {
            System.out.print(currentNode.data + " -> ");
            currentNode = currentNode.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtBeginning(20);
        list.insertAtBeginning(10);
        list.insertAtLast(40);
        list.insertAtMiddle(30, 2);

        list.display();
    }
}
