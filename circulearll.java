/*import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Main {

    Node head;

    // Insert at the end
    void insert(int data) {
        Node newNode = new Node(data);

        // If list is empty
        if (head == null) {
            head = newNode;
            newNode.next = head;
            return;
        }

        Node temp = head;

        // Reach the last node
        while (temp.next != head) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.next = head;
    }

    // Display Circular Linked List
    void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;
        int sum = 0;

        do {
            System.out.print(temp.data + " ");
            sum += temp.data;
            temp = temp.next;
        } while (temp != head);

        System.out.println("\nSum of elements: " + sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Main m = new Main();

        System.out.println("Enter elements (-1 to stop):");

        int data = sc.nextInt();

        while (data != -1) {
            m.insert(data);
            data = sc.nextInt();
        }

        System.out.print("Circular Linked List: ");
        m.display();

        sc.close();
    }
}*/


import java.util.*;
class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

    class Main{
        Node head;
        void insert(int data){
            Node newNode = new Node(data);
            if(head == null){
                head = newNode;
                newNode.next = head;
                return;
            }
            Node temp = head;
            while(temp.next != head){
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.next = head;
        }
        void display(){
            if(head == null){
                System.out.println("List is empty : ");
                return;
            }
            Node temp = head;
            do{
                System.out.print(temp.data + " ");
                temp = temp.next;
            }while(temp != head);
            System.out.println();
        }

        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            Main m = new Main();
            int data = sc.nextInt();
            while(data != -1){
                m.insert(data);
                data = sc.nextInt();
            }
            m.display();
            sc.close();
        }
    }