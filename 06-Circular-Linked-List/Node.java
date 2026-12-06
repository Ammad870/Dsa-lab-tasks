
// public class Node {
//     static Day first = null;

//     static void addFirst(String name) {
//         Day d = new Day();
//         d.name = name;

//         if (first == null) {
//             first = d;
//             d.next = first;
//             return;
//         }

//         Day last = first;
//         while (last.next != first) {
//             last = last.next;
//         }

//         d.next = first;
//         last.next = d;
//         first = d;
//     }

//     static void addLast(String name) {
//         Day d = new Day();
//         d.name = name;

//         if (first == null) {
//             first = d;
//             d.next = first;
//             return;
//         }

//         Day last = first;
//         while (last.next != first) {
//             last = last.next;
//         }

//         last.next = d;
//         d.next = first;
//     }

//     static void deleteFirst() {
//         if (first == null) {
//             System.out.println("List is empty");
//             return;
//         }

//         if (first.next == first) {
//             first = null;
//             return;
//         }

//         Day last = first;
//         while (last.next != first) {
//             last = last.next;
//         }

//         first = first.next;
//         last.next = first;
//     }

//     static void deleteLast() {
//         if (first == null) {
//             System.out.println("List is empty");
//             return;
//         }

//         if (first.next == first) {
//             first = null;
//             return;
//         }

//         Day temp = first;

//         while (temp.next.next != first) {
//             temp = temp.next;
//         }

//         temp.next = first;
//     }

//     static void display() {
//         if (first == null) {
//             System.out.println("List is empty");
//             return;
//         }

//         Day temp = first;

//         do {
//             System.out.print(temp.name + " -> ");
//             temp = temp.next;
//         } while (temp != first);

//         System.out.println("Back to " + first.name);
//     }

//     public static void main(String[] args) {

//         String[] names = {
//             "Monday", "Tuesday", "Wednesday",
//             "Thursday", "Friday", "Saturday", "Sunday"
//         };

//         for (int i = 0; i < names.length; i++) {
//             addLast(names[i]);
//         }

//         System.out.println("Original List:");
//         display();

//         addFirst("Sunday2");
//         System.out.println("\nAfter Add First:");
//         display();

//         addLast("Monday2");
//         System.out.println("\nAfter Add Last:");
//         display();

//         deleteFirst();
//         System.out.println("\nAfter Delete First:");
//         display();

//         deleteLast();
//         System.out.println("\nAfter Delete Last:");
//         display();
//     }
// }

// class Day {
//     String name;
//     Day next;
// }
