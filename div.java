import java.util.Scanner;
public class div {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = steps(n);
        System.out.println("No of steps reduced into 0: "+ ans);
    }
    static int steps(int n){
        int c = 0;
        while(n != 0){
            if(n % 2 == 0)
                n /= 2;
            else
                n = n-1;
                c++;   
        }
        return c;
    }
}
