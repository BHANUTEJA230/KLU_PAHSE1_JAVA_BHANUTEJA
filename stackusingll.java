import java.util.*;
class Node{
    int data;
    Node next;
    
    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class Stack{
    private Node top;
    Stack(){
        top = null;
    }
public void push(int data){
    Node n = new Node(data);
    n.next = top;
    top = n;
    System.out.println(data);
}
public void pop(){
    if(top == null){
        System.out.println("Stack is empty : ");
        return;
    }
        int value = top.data;
        top = top.next;
        System.out.println(value);
}
public void peek(){
    if(top == null){
        System.out.println("empty");
        return;
    }
    System.out.println(top.data);
}
public void display(){
    if(top == null){
        System.out.println("empty : ");
        return;
    }
    Node temp = top;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
    }
    System.out.println();
}
}
class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Stack s = new Stack();
        int data = sc.nextInt();
        int choice = sc.nextInt();
        while(true){
            System.out.println("case 1 : push");
            System.out.println("case 2 : pop");
            System.out.println("case 3 : peek");
            System.out.println("case 4 : display");
            System.out.println("case 4 : exit");
            System.out.println("Enter your choice ");
            
        }
        switch(choice){
            case1 :
            int data = sc.nextInt();
            s.push(data);
            return;
            
            case2 :
            s.pop();
            return;
            
            case3 :
            s.peek();
            return;
            
            case4 :
            s.display();
            return;
        }
        
    }
}