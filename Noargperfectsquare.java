import java.util.*;
public class Noargperfectsquare {
    public static void main(String[] args){
        perfectsquare();
    }
    static void perfectsquare(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int j = 0;
        for(int i = 1;i<=n/2;i++){
            if(i * i == n){
                j = 1;
            }
        }
        if(j == 1){
            System.out.print("perfect square");
        }else{
            System.out.println("Not a perfect square ");
        }
    }
}
