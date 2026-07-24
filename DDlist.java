/*import java.util.*;
class Node {
    int data;
    Node prev;
    Node next;
    Node(int data){
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}
class Main{
    Node head;
    void insert(int data){
        Node first = new Node(data);
        if(head == null){
            first = n;
        }else{
            Node temp = head;
            while(temp != null){
                temp = temp.next;
                temp.next = n;
                n.prev = temp;
            }
        }
    }
}*/

import java.util.*;

class Node {
    int data;
    Node prev, next;
    Node(int d) {
        this.data = d;
        this.prev = null;
        this.next = null;
    }
}

 class Main {
    Node first;

    void insert(int d) {
        Node n = new Node(d);
        if (first == null)
            first = n;
        else {
            Node temp = first;
            while (temp.next != null)
                temp = temp.next;
            temp.next = n;
            n.prev = temp;
        }
    }

    void display() {
        Node temp = first;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Scanner  obj= new Scanner(System.in);
        Main m = new Main();
        int d = obj.nextInt();
        while (d != -1) {
            m.insert(d);
            d=obj.nextInt();
        }
        m.display();
    }
}