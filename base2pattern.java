//base 2 pattern 12345
import java.util.Scanner;
class base2pattern {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 0;i<n;i++,System.out.println()){
            for(int j = 0;j<=i;j++){
                System.out.print("*");
            }
        }
    }
}