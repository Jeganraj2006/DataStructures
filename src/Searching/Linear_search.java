package Searching;
import java.util.*;
public class Linear_search {
	public static int linearSearch(int data[],int target) {
		for(int i=0;i<data.length;i++ ) {
			if(data[i]==target) return i;
		}return -1;
	}
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int data[]=new int[sc.nextInt()];
		for(int i=0;i<data.length;i++) {
			data[i]=sc.nextInt();
		}
		if(linearSearch(data,sc.nextInt())!=-1 ) {
			System.out.println("the element having");
		}else {
			System.out.println("the elment is missing");
		}
	}
}
