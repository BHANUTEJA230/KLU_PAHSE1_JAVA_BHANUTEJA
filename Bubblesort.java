import java.util.*;
public class Bubblesort {
    public static void main(String[] args){9        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0;i<n;i++){
        for(int j = 0;j<n-1;j++){
            if(arr[j] > arr[j+1]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
            }
        }
    }
    System.out.print("Sorteed array : ");
        for(int num : arr){
        System.out.print(num + " ");
        }
    }
    
}
