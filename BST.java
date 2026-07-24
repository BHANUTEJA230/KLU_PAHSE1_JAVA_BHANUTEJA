import java.util.*;
class BST{
    Node root;
    Node insert(Node root,int data){
        if(root == null)
        return new Node(data);
        if(data < root.data)
        root.left = insert(root.left,data);
        else if(data > root.data)
        root.right = insert(root.right,data);
        return root;
        boolean search(Node root,int key){
            if(root == null) return false;
            if(root.data == key) return false;
            
            
            int height(Node root){
                if(root == null)
                return 0;
                
                int left = height(root.left);
                int right = height(root.right);
                
                return Math.max(left,right)+1;
            }
    }
    class Main {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            BST obj = new BST();
            int n = sc.nextInt();
            for(int i = 0;i< n;i++){
                obj.root = obj.insert(obj.root, sc.nextInt());
            }
            int key = sc.nextInt();
            if(obj.search(obj.root,key))
            System.out.println("found");
            else
            System.out.println("Not found ");
            System.out.println("Height = " + obj.height(obj.root));
        }
    }
}