class Node {
    String value;
    Node next;

    Node(String value) {
        this.value = value;
        this.next = null;
    }
}

class LinkedList {
    Node head;
    int size = 0;

    void insertHead(String value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
        size++;
    }

    void insertLast(String value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }

        size++;
    }

    void insertByIndex(int index, String value) {
        if (index < 0 || index >= size) {
            return;
        }

        if (index == 0) {
            insertHead(value);
            return;
        }

        Node newNode = new Node(value);
        Node current = head;
        Node prev = null;
        int i = 0;

        while (i < index) {
            prev = current;
            current = current.next;
            i++;
        }

        prev.next = newNode;
        newNode.next = current;
        size++;
    }

    void updateByIndex(int index, String value) {
        if (index < 0 || index >= size)
            return;

        Node current = head;
        int i = 0;
        while (i < index) {
            current = current.next;
            i++;
        }

        current.value = value;
    }

    void removeFirst() {
        if (head != null) {
            head = head.next;
            size--;
        }
    }

    void removeLast() {
        if (head == null)
            return;

        if (head.next == null) {
            head = null;
        } else {
            Node current = head;
            Node prev = null;

            while (current.next != null) {
                prev = current;
                current = current.next;
            }

            prev.next = null;
        }

        size--;
    }

    void removeByIndex(int index) {
        if (index < 0 || index >= size)
            return;

        if (index == 0) {
            removeFirst();
            return;
        }

        Node current = head;
        Node prev = null;
        int i = 0;

        while (i < index) {
            prev = current;
            current = current.next;
            i++;
        }

        prev.next = current.next;
        size--;
    }

    void print() {
        Node current = head;
        while (current != null) {
            System.out.println(current.value + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }
}

public class Index {
    public static void main(String args[]) {
        LinkedList list = new LinkedList();
        list.insertHead("Bu birinchi indexda");
        list.insertLast("Bu oxirgi indexda");
        list.insertLast("Bu oxirgi indexda 2");
        list.insertByIndex(2, "Bu ikkinchi indexda");
        list.updateByIndex(2, "Ikkinchi index o'zgartirildi");
        list.removeFirst();
        list.removeLast();
        list.removeByIndex(0);
        list.print();
    }
}

// public class Index {
// public static class Node {
// int value;
// Node next;

// Node(int value) {
// this.value = value;
// this.next = null;
// }
// }

// public static class SLL {
// Node head;

// void insertAtHead(int value) {
// Node newNode = new Node(value);
// newNode.next = head;
// head = newNode;
// }

// void print() {
// Node current = head;
// while (current != null) {
// System.out.println(current.value);
// current = current.next;
// }
// }
// }

// public static void main(String args[]) {
// SLL sll = new SLL();
// sll.insertAtHead(1);
// sll.insertAtHead(2);
// sll.insertAtHead(3);
// sll.print();
// }
// }

// // import java.util.ArrayList;

// // public class Index {

// // public static void main(String args[]) {
// // // ArrayList<Integer> arr = new ArrayList<>();

// // // arr.add(1);
// // // arr.add(2);
// // // arr.add(3);

// // // arr.set(2, 10);
// // // arr.remove(1);
// // // System.out.println(arr);

// // }
// // }