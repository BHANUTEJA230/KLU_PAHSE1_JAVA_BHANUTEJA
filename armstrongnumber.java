import java.util.*;
public class armstrongnumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int count = 0;
        int n = sc.nextInt();
        int x = n;
        while(n != 0){
            int digit = n%10;
            count++;
            n /= 10;
        }
        n = x;
        int p = 0;
        while(x != 0){
            int digit = x % 10;
            p += Math.pow(digit,count);
            x /= 10;
        }
        if(n == p){
            System.out.print("Armstrong number : ");
        }else{
            System.out.println("Not an ArmStrong number : ");
        }
    }
}
