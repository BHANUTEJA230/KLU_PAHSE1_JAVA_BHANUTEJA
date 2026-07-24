import java.util.*;
 public class  NoArg {
    public static void main(String[] args){
        power();
    }
    static void power(){
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        int b = sc.nextInt();
        int ans = 1;
        while(p != 0){
            ans *= b;
            p--;
        }
        System.out.println(ans);
    }
}
