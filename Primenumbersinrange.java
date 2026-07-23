import java.util.*;
class Primenumbersinrange {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int c = 0;
        for(int i = m;i<=n;i++){
            c = 0;
            for(int j = 2;j<i/2;j++){
                if(i % j == 0){
                    c++;
                    break;
                }
            }
            if(c == 0){
                System.out.print(i + " ");
            }
        }
    }
}