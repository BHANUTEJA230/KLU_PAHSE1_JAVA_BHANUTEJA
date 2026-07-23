import java.util.*;
public class Adamnumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sq1 = n*n;
        int temp = 0;
        while(n != 0){
            int digit = n % 10;
            temp = temp *10+digit;
            n /= 10;
        }
        int sq2 = temp*temp;
        int sq3 = 0;
        while(sq2 != 0){
            int digit = sq2 % 10;
            sq3 = sq3*10+digit;
            sq2 /= 10;
        }
        if(sq3 == sq1){
            System.out.println("Adam number : ");
        }else{
            System.out.println("Not an Adam number : ");
        }
    }
}
