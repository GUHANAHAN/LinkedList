import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LinkedList1 {
    Node head = null;

    void InsertAtBegining(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    void InsertAtEnd(int data) {
        if (head == null) {
            InsertAtBegining(data);
            return;
        }
        Node newNode = new Node(data);
        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    void InsertAtPosition(int pos, int data) {
        if (pos == 1) {
            InsertAtBegining(data);
            return;
        }

        Node newNode = new Node(data);
        Node temp = head;

        for (int i = 0; i < pos - 2 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) return;

        newNode.next = temp.next;
        temp.next = newNode;
    }

    void deleteAtBegining() {
        if (head == null) {
            System.out.print("List empty");
            return;
        }
        head = head.next;
    }

    void DeleteAtEnd() {
        if (head == null) {
            System.out.print("List empty");
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }

        Node temp = head;

        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;
    }

    void DeleteAtPosition(int pos) {
        if (head == null) {
            System.out.print("List empty");
            return;
        }

        if (pos == 1) {
            head = head.next;
            return;
        }

        Node temp = head;

        for (int i = 0; i < pos - 2 && temp.next != null; i++) {
            temp = temp.next;
        }

        if (temp.next != null)
            temp.next = temp.next.next;
    }

    void DeleteByKey(int key) {
        if (head == null) {
            System.out.print("List empty");
            return;
        }

        if (head.data == key) {
            head = head.next;
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.data != key) {
            temp = temp.next;
        }

        if (temp.next != null)
            temp.next = temp.next.next;
    }

    void display() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.print("null\n");
    }

    public static void main(String[] args) {
        LinkedList1 ob = new LinkedList1();

        ob.InsertAtBegining(10);
        ob.InsertAtEnd(20);
        ob.InsertAtEnd(30);
        ob.InsertAtPosition(2, 15);

        ob.display();

        ob.DeleteByKey(20);
        ob.display();
    }
}