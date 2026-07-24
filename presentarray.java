import java.util.*;
public class presentarray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int value = sc.nextInt();
        int flag = 0;
        for(int i = 0;i<n;i++){
            if(arr[i] == value){
                flag = 1;
            }
        }
        if(flag == 1){
            System.out.println("Present");
        }else{
            System.out.println("Not present : ");
        }
    }
}
