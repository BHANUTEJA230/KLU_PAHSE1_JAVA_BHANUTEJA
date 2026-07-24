import java.util.*;
public class NoArgreturn {
    public static void main(String[] args){
        int ans = occurance();
        System.out.println("Count : " + ans);
    }
    static int occurance(){
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int count = 0;
        while(m != 0){
            int digit = m % 10;
            if(digit == n){
                count++;
            }
            m /= 10;
        }
        return count;
    }
}
