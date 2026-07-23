import java.util.*;
class Reversenum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = 0;
        while(n != 0){
            int digit = n%10;
            temp = temp*10+digit;
            n /= 10;
        }
        System.out.println("Reverse number: " + temp);
    }
}