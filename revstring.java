import java.util.*;
class revstring{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String m = sc.nextLine();
        String rev = "";
        for(int i = m.length()-1;i>=0;i--){
            rev += m.charAt(i);
        }
        System.out.println(rev);
    }
}