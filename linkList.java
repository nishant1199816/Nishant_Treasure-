public class linkList {
    Node head; // Head of the linked list

    // Node class
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;  // Fixed mistake: Initialize next as null
        }
    }

    // 1️⃣ Insert at the beginning
    public void insertAtFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // 2️⃣ Insert at the end
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // 3️⃣ Insert at a specific position
    public void insertAtPosition(int data, int position) {
        if (position == 0) {
            insertAtFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node temp = head;
        for (int i = 0; i < position - 1 && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Position out of bounds");
            return;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // 4️⃣ Delete from the beginning
    public void deleteFromBeginning() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        head = head.next;
    }

    // 5️⃣ Delete from the end
    public void deleteFromEnd() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node secondLastNode = head;
        while (secondLastNode.next.next != null) {
            secondLastNode = secondLastNode.next;
        }
        secondLastNode.next = null;
    }

    // 6️⃣ Search for an element
    public boolean search(int key) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == key) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    // 7️⃣ Reverse the linked list
    public void reverse() {
        Node prev = null, current = head, next;
        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }

    // 8️⃣ Print the linked list
    public void PrintList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    public static void main(String[] args) {
        linkList list = new linkList();

        // Inserting elements
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtFirst(5);
        list.insertAtPosition(15, 2);

        System.out.println("Linked list after insertions:");
        list.PrintList();

        // Deleting elements
        list.deleteFromBeginning();
        list.deleteFromEnd();

        System.out.println("Linked list after deletions:");
        list.PrintList();

        // Searching an element
        int searchKey = 15;
        if (list.search(searchKey)) {
            System.out.println(searchKey + " found in the list.");
        } else {
            System.out.println(searchKey + " not found in the list.");
        }

        // Reversing the list
        list.reverse();
        System.out.println("Linked List after reversing:");
        list.PrintList();
    }
}
