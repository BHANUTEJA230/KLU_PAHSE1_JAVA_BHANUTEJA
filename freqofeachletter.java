import java.util.*;
public class freqofeachletter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String m = sc.nextLine();
        int[] freq = new int[256];
        for(int i = 0;i<m.length();i++){
            char ch = m.charAt(i);
            freq[ch]++;
        }
        for(int i =0;i<m.length();i++){
                char ch = m.charAt(i);
                System.out.println(ch + ":" + freq[ch]);
        }
    }
}
