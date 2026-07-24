import java.util.*;

class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}

class LinkedList {

    Node first;

    void insert(int d) {
        Node n = new Node(d);

        if (first == null) {
            first = n;
            return;
        }

        Node temp = first;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = n;
    }

    void maxElement() {
        if (first == null) {
            System.out.println("Linked List is Empty");
            return;
        }

        int max = first.data;
        Node temp = first.next;

        while (temp != null) {
            if (temp.data > max) {
                max = temp.data;
            }
            temp = temp.next;
        }

        System.out.println("Maximum Element = " + max);
    }

    void display() {
        Node temp = first;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedList list = new LinkedList();

        System.out.println("Enter elements (-1 to stop):");

        int d = sc.nextInt();

        while (d != -1) {
            list.insert(d);
            d = sc.nextInt();
        }

        list.display();
        list.maxElement();
    }
}