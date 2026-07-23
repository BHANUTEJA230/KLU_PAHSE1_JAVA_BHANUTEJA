import java.util.*;
class NumberPattern2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int rows = 1;rows<=n;rows++){
            for(int col = 0;col<n;col++){
                System.out.print(col+1);
            }
            System.out.println();
        }
    }
}