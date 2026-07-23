import java.util.Scanner;
public class TCSperfectsquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = 0;
        for(int i = 1;i<=n/2;i++){
            if(i * i == n){
                m = 1;
                break;
            }
        }
        if(m == 1){
            System.out.println("Perfect square : ");
        }else{
            System.out.println("Not a perfect square : ");
        }
    }
}

