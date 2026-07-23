//base 5 pattern 1357
import java.util.Scanner;
class base5pattern {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 0;i<n;i++,System.out.println()){
            for(int j = 0;j<n-i-1;j++)
                System.out.print(" ");
                for(int j = 0;j<n;j++)
                    System.out.print("*");
        }
    }
}