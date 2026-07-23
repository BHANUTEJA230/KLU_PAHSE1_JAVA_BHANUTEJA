import java.util.*;
class Tablewithoutstar {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int n = sc.nextInt();
        int sum = 0;
        for(int i = 1;i<=n;i++){
            sum += t;
            System.out.printf("%02d * %02d = %02d\n",t,i,sum);
            
        }
    }
}