import java.util.*;
public class withArgwithreturn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = poweroftwo(n);
        if(ans == 1){
            System.out.println("It is a power of two : ");
        }else{
            System.out.println("It is not a power of two : ");
        }
    }
    static int poweroftwo(int n){
        while(n % 2 == 0){
            n /= 2;
        }
        return n;
    }
}
