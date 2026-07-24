import java.util.*;
public class freq {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String m = sc.nextLine();
        int[] freq = new int[256];
        int count = 0;
        for(int i = 0;i<m.length();i++){
            char ch =m.charAt(i);
            freq[ch]++;
        }
        for(int i = 0;i<freq.length;i++){
            if(freq[i] == 1){
                count++;
            }
        }
        System.out.println("No.of unique characters in the guven sord are : " + count);
    }
}
