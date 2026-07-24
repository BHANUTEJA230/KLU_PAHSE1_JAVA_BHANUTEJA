import java.util.*;
class togglestring{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String m = sc.nextLine();
        for(char c : m.toCharArray()){
            if(c >= 'A' && c <= 'Z'){
                c = (char)(c+32);
                System.out.print(c);
            }else if(c >= 'a' && c <= 'z'){
                c = (char)(c-32);
                System.out.print(c);
            }
        }
    }
}