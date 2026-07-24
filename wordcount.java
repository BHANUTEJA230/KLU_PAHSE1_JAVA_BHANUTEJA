import java.util.*;
class wordcount{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String m = sc.nextLine();
        int count = 0;
        for(char n : m.toCharArray()){
            if(n == ' '){
                count++;
            }
        }
        System.out.println(count+1);
    }
}