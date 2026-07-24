import java.util.*;
class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class singlelinkedlist {
    Node head;

    void insert(int data){
    Node newNode = new Node(data);
    if(head == null){
    head = newNode;
    return;
    }
    Node temp = head;
    while(temp.next != null){
    temp = temp.next;
    }
    temp.next = newNode;
    }

    void display(){
    if(head == null){
    System.out.println("List is empty : " );
    return;
    }
    Node temp = head;
        while(temp != null){
    System.out.print(temp.data + " " );
    temp = temp.next;
        }
    }

    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    singlelinkedlist m = new singlelinkedlist();
    System.out.println("Enter the elements for the single linked list: ");
    int data = sc.nextInt();
    while(data != -1){
        m.insert(data);
        data = sc.nextInt();
    }
    m.display();
    }
}
