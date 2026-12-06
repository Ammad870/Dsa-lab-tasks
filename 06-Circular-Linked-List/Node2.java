
import java.util.Scanner;

class Day {
    String name;
    Day next;
}

public class Node2 {

    static Day first = null;

    static void createList() {
        String[] names = {
            "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday", "Sunday"
        };

        first = new Day();
        first.name = names[0];

        Day last = first;

        for (int i = 1; i < names.length; i++) {
            Day n = new Day();
            n.name = names[i];

            last.next = n;
            last = n;
        }

        last.next = first;
    }

    static void insertEnd(String name) {
        Day n = new Day();
        n.name = name;

        Day temp = first;

        while (temp.next != first) {
            temp = temp.next;
        }

        temp.next = n;
        n.next = first;
    }

    static void insertBeginning(String name) {
        Day n = new Day();
        n.name = name;

        Day temp = first;

        while (temp.next != first) {
            temp = temp.next;
        }

        n.next = first;
        temp.next = n;
        first = n;
    }

    static void insertAfter(String value, String name) {
        Day temp = first;

        do {
            if (temp.name.equalsIgnoreCase(value)) {
                Day n = new Day();
                n.name = name;

                n.next = temp.next;
                temp.next = n;

                System.out.println("Inserted Successfully");
                return;
            }

            temp = temp.next;

        } while (temp != first);

        System.out.println("Value Not Found");
    }

    static void deleteByValue(String value) {
        Day temp = first;
        Day prev = null;

        do {
            if (temp.name.equalsIgnoreCase(value)) {

                if (temp == first && first.next == first) {
                    first = null;
                    return;
                }

                if (temp == first) {
                    Day last = first;

                    while (last.next != first) {
                        last = last.next;
                    }

                    first = first.next;
                    last.next = first;
                } 
                else {
                    prev.next = temp.next;
                }

                System.out.println("Deleted Successfully");
                return;
            }

            prev = temp;
            temp = temp.next;

        } while (temp != first);

        System.out.println("Value Not Found");
    }

    static void search(String value) {
        Day temp = first;
        int index = 0;

        do {
            if (temp.name.equalsIgnoreCase(value)) {
                System.out.println("Found at index: " + index);
                return;
            }

            temp = temp.next;
            index++;

        } while (temp != first);

        System.out.println("Value Not Found");
    }

    static void countNodes() {
        int count = 0;
        Day temp = first;

        do {
            count++;
            temp = temp.next;
        } while (temp != first);

        System.out.println("Total Nodes: " + count);
    }

    static void countCharacters() {
        int sum = 0;
        Day temp = first;

        do {
            sum += temp.name.length();
            temp = temp.next;
        } while (temp != first);

        System.out.println("Total Characters: " + sum);
    }

    static void display() {
        Day temp = first;

        do {
            System.out.print(temp.name + " -> ");
            temp = temp.next;
        } while (temp != first);

        System.out.println("Back to " + first.name);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        createList();

        int choice;
        String name, value;

        do {
            System.out.println("\nCircular Linked List");
            System.out.println("1. Insert at End");
            System.out.println("2. Insert at Beginning");
            System.out.println("3. Insert After a Value");
            System.out.println("4. Delete by Value");
            System.out.println("5. Search a Value");
            System.out.println("6. Count Nodes");
            System.out.println("7. Count Characters");
            System.out.println("8. Display List");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter name: ");
                name = sc.nextLine();
                insertEnd(name);
            }

            else if (choice == 2) {
                System.out.print("Enter name: ");
                name = sc.nextLine();
                insertBeginning(name);
            }

            else if (choice == 3) {
                System.out.print("Enter value: ");
                value = sc.nextLine();

                System.out.print("Enter new name: ");
                name = sc.nextLine();

                insertAfter(value, name);
            }

            else if (choice == 4) {
                System.out.print("Enter name to delete: ");
                value = sc.nextLine();
                deleteByValue(value);
            }

            else if (choice == 5) {
                System.out.print("Enter name to search: ");
                value = sc.nextLine();
                search(value);
            }

            else if (choice == 6) {
                countNodes();
            }

            else if (choice == 7) {
                countCharacters();
            }

            else if (choice == 8) {
                display();
            }

            else if (choice == 9) {
                System.out.println("Program Ended");
            }

            else {
                System.out.println("Invalid Choice");
            }

        } while (choice != 9);

        sc.close();
    }
}
