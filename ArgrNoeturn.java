import java.util.*;
public class ArgrNoeturn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Automorphic(n);

    }
    static void Automorphic(int n){
        int sq = n*n;
        int x = n;
        int count = 0;
        while(n != 0){
            n = n/10;
            count++;
        }
        int value = (int)Math.pow(10,count);
        if(sq % value == x){
            System.out.println("Automorphic number : ");
        }else{
            System.out.println("Not an Automorphic number :");
        }
        }
    }
