class Node {
    int data;
    Node next;
    Node(int d) { data = d; next = null; }
}

public class LinkedListImpl {
    Node head;

    // Insert
    public void insert(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
    }

    // Delete by Value
    public void delete(int value) {
        Node temp = head, prev = null;
        if (temp != null && temp.data == value) {
            head = temp.next;
            return;
        }
        while (temp != null && temp.data != value) {
            prev = temp;
            temp = temp.next;
        }
        if (temp == null) return;
        prev.next = temp.next;
    }

    // Update
    public void update(int index, int value) {
        Node temp = head;
        int count = 0;
        while (temp != null) {
            if (count == index) {
                temp.data = value;
                return;
            }
            count++;
            temp = temp.next;
        }
    }

    // Traverse
    public void traverse() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}