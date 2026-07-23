import java.util.Scanner;
public class harshadnumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = n;
        int sum = 0,d;
        while(n != 0){
            d = n%10;
            sum += d;
            n/=10;
        }
        if(x % sum == 0){
            System.out.println("Harshad number : ");
        }else{
            System.out.println("Nivas number : ");
        }
    }
}
