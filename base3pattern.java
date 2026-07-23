//base 3 pattern 54321
import java.util.Scanner;
class base3pattern {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 0;i<n;i++,System.out.println()){
            for(int j = 0;j<n-i;j++){
                System.out.print("*");
            }
        }
    }
}