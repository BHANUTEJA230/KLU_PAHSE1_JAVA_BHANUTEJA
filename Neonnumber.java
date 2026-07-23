import java.util.*;
public class Neonnumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sq = n*n;
        int sum = 0;
        while(sq != 0){
            int digit = sq%10;
            sum += digit;
            sq /= 10;
        }
        if(sum == n){
            System.out.println("Neonnumber");
        }else{
            System.out.println("Not a Neonnumber");
        }
    }
}