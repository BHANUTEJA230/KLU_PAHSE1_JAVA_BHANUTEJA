import java.util.*;
class charcount{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String m = sc.nextLine();
        int count = 0;
        for(char c : m.toCharArray()){
            count++;
        }
        System.out.println(count);
    }
}