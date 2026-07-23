import java.util.*;
import java.lang.*;
import java.io.*;

class NPATTERN
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i = 0;i<n;i++){
		    for(int j = 0;j<n;j++){
		        if(j == 0||j == n-1||i == j){
		            System.out.print("*");
		        }else{
		            System.out.print(" ");
		        }
		    }
		    System.out.println();
		}

	}
}
