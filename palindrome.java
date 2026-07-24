import java.util.*;
class palindrome{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String m = sc.nextLine();
        String c = "";
        for(int i = m.length()-1;i>=0;i--){
            c += m.charAt(i);
        }
        if(m.equals(c)){
            System.out.println("Palindrome : ");
        }else{
            System.out.println("Not a palindrome :");
        }
    }
}