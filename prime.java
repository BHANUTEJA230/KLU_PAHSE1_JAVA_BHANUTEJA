import java.util.*;
class prime {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int c = 0;
        for(int i = 2;i<=n/2;i++){
            if(n % i == 0){
                c++;
                System.out.println("Not prime");
                break;
            }
        }
        if(c == 0){
            System.out.println("Prime : ");
        }
    }
}