import java.util.*;
class UCtoLC{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String m = sc.nextLine();
        for(char c : m.toCharArray()){
            c = (char)(c-32);
            System.out.print(c);
        }
    }
}