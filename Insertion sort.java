import java.util.*;
public class Insertionsort {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 1;i<n;i++){
            int j = i-1;
            int key = i;
            while(j >= 0 && arr[j] > arr[key]){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = arr[key];
        }
    }
    
}
