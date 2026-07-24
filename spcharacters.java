import java.util.*;
class UCtoLC{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String m = sc.nextLine();
        int count = 0;
        for(char c : m.toCharArray()){
            if(!((c >= 'A' && c <= 'Z')||(c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')))
            count++;
        }
        System.out.println(count);
    }
}