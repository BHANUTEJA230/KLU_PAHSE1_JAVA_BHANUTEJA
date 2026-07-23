import java.util. *;
public class Amicouplepair {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int m = sc.nextInt();
     int n = sc.nextInt();
     int sum1 = 0;
     for(int i = 1;i<=m/2;i++){
        if(m % i == 0){
            sum1 += i;
        }
     }
     int sum2 = 0;
     for(int i = 1;i<=n/2;i++){
        if(n % i == 0){
            sum2 += i;
        }
     }
     if(sum1 == n && sum2 == m){
        System.out.println("The given number are a Ami-Couple Pair : ");
     }else{
        System.out.println("The given numbers are not a Ami-Couple Pair : ");
     }
    }
}
 