import java.util.*;
public class Duplicateelementcount {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String m = sc.nextLine();
        int count = 0;
        int freq[] = new int[256];
        for(int i = 0;i<m.length();i++){
            char ch = m.charAt(i);
            freq[ch]++;
        }
        for(int i = 0;i < freq.length;i++){
            if(freq[i] > 1){
                count++;
                System.out.println((char)(i));
            }
        }
        System.out.println(count);
    }
}
