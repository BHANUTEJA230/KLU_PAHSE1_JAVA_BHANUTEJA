import java.util.*;
public class evendivisibleby3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int count = 0;
        int sum = 0;
        for(int i = 0;i<n;i++){
            if(arr[i] % 6 == 0){
                count++;
                sum += arr[i];
            }
        }
        float avg = (float)(sum / count);
        System.out.printf("%.2f",avg);
    }
}
