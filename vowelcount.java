import java.util.*;
class vowelcount{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String m = sc.nextLine();
        int count = 0;
        for(int i = 0;i<m.length();i++){
            char c = m.charAt(i);
            if(c == 'a'||c == 'e'||c == 'i'||c == 'o'||c == 'u')
            count++;
        }
        System.out.println(count);
    }
}