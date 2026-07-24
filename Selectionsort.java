import java.util.*;
public class Selectionsort {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0;i<n;i++){
            int minindex = i;
            for(int  j = i+1;j<n;j++){
                if(arr[minindex] > arr[j]){
                    minindex = j;
                }
                int temp = arr[minindex];
                arr[minindex] = arr[i];
                arr[i] = temp;
            }
        }
        System.out.print("Sorted array is : ");
        for(int num : arr){
            System.out.print(num + " ");
        }
    }
}
