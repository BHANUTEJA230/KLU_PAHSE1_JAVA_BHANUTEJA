import java.util.*;
public class witharg {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = reverse(n);
        if(ans == n){
            System.out.println(true);
        }else{
            System.out.println(false);
        }
    }
    static int reverse(int n){
        int x = n;
        int rev1 = 0;
        while(n != 0){
            int digit = n % 2;
            rev1 = rev1*10+digit;
            n /= 10;
        }
            int rev2 = 0;
            while(rev1 != 0){
                int digit1 = rev1 % 10;
                rev2 = rev2 * 10+digit1;
                rev1 /= 10;
            }
            return rev2;
        }
    }
