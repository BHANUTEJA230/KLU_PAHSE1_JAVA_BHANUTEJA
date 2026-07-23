import java.util.*;
import java.lang.*;
import java.io.*;

class XPATTERN
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i = 0;i<n;i++){
		    for(int j = 0;j<n;j++){
		        if(j == i||j==n-i-1){
		            System.out.print("*");
		        }else{
		            System.out.print(" ");
		        }
		    }
		    System.out.println();
		}

	}
}
