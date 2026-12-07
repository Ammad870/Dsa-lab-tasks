# DSA Lab Tasks

Java implementations from my Data Structures and Algorithms course labs.

## Topics

- Arrays and traversal
- Time complexity (O(n), O(n^3))
- Space complexity (in-place vs extra array)
- Dynamic arrays (ArrayList, grow and shrink)
- Singly linked list
- Circular-linked-list

## Contents

| Folder | What is inside | Complexity |
|---|---|---|
| 01-arrays | Traversing an int array and a String array | O(n + m) time, O(1) space |
| 02-time-complexity | Sum with for-each and index loops, nested loops over 3 levels | O(n) and O(n^3) time |
| 03-space-complexity | Array reverse (in place and new array), double all values | O(1) and O(n) space |
| 04-dynamic-array | ArrayList basics, manual grow and shrink of an array | O(1) amortized add, O(n) resize |
| 05-linked-list | Insert at start, end and index, display | O(1) to O(n) |
| 06-circular-linked-list | Add/delete at start and end, insert after value, delete by value, search, count, display, menu driven program | O(1) to O(n) |

Each folder has its own README with details.

## How to run

```
cd 05-linked-list
javac SinglyLinkedList.java
java SinglyLinkedList
```

The same steps work for any other folder. Compile the file you want with `javac` and run it with `java` using the class name.
