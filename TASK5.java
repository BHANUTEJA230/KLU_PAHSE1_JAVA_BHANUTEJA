import java.util.*;
class TASK5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int c = 0;
        for(int i = 0;i<n;i++){
            if(i % 2 == 0){
                c = 1;
            }else{
                c = 2;
            }
            for(int j = 0;j<=i;j++){
                System.out.print(c + "  ");
                c += 2;
            }
            System.out.println();
        }
    }
}