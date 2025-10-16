import java.util.Scanner;

// Node class used to build the linked list
class IntNode {
    private int data;
    private IntNode link;

    public IntNode(int data, IntNode link) {
        this.data = data;
        this.link = link;
    }

    public int getData() {
        return data;
    }

    public IntNode getLink() {
        return link;
    }

    public void setLink(IntNode link) {
        this.link = link;
    }
}

// Linked list version of IntSortedList
public class LinkedIntSortedList {
    private IntNode head;
    private int size;

    // Constructor
    public LinkedIntSortedList() {
        head = null;
        size = 0;
    }

    // Check if list is empty
    public boolean empty() {
        return head == null;
    }

    // Return the number of nodes in the list
    public int length() {
        return size;
    }

    // Insert integer while maintaining sorted order
    public void insert(int x) {
        IntNode newNode = new IntNode(x, null);
        if (head == null || x < head.getData()) {
            newNode.setLink(head);
            head = newNode;
        } else {
            IntNode current = head;
            while (current.getLink() != null && current.getLink().getData() < x) {
                current = current.getLink();
            }
            newNode.setLink(current.getLink());
            current.setLink(newNode);
        }
        size++;
    }

    // Delete one occurrence of integer x
    public boolean delete(int x) {
        if (head == null) return false;
        if (head.getData() == x) {
            head = head.getLink();
            size--;
            return true;
        }

        IntNode current = head;
        while (current.getLink() != null && current.getLink().getData() != x) {
            current = current.getLink();
        }

        if (current.getLink() == null) return false;
        current.setLink(current.getLink().getLink());
        size--;
        return true;
    }

    // Display all integers, 8 per line
    public void show() {
        IntNode cursor = head;
        int count = 0;
        while (cursor != null) {
            System.out.print(cursor.getData() + " ");
            count++;
            if (count % 8 == 0)
                System.out.println();
            cursor = cursor.getLink();
        }
        System.out.println();
    }

    // Main method for demonstration
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LinkedIntSortedList sortedList = new LinkedIntSortedList();

        System.out.println("Enter positive integers (end with a negative number):");
        int count = 0;

        while (true) {
            int num = input.nextInt();
            if (num < 0) break;
            sortedList.insert(num);
            count++;
        }

        System.out.println("\nNumber of positive integers read: " + count);
        System.out.println("Sorted integers:");
        sortedList.show();

        // Optional: test delete
        System.out.print("\nEnter a number to delete: ");
        int del = input.nextInt();
        if (sortedList.delete(del)) {
            System.out.println("Deleted " + del + " successfully.");
        } else {
            System.out.println(del + " not found in the list.");
        }

        System.out.println("Updated sorted list:");
        sortedList.show();

        input.close();
    }
}
