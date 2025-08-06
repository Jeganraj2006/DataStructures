package LinkedList;
import java.util.*;
public class Problems {
	public static void main(String[]args) {
		int arr[]= {14,5,7,23,6};
		List<Integer> li=new LinkedList<>();
		int sum=0;
		for (int data:arr) {
			sum=0;
			for(int i=2;i<data/2;i++) {
				if(data%i==0) {
					sum+=data;
					break;
				}
			}if(sum==0) li.add(data);
		}int fact=0,tsum=0;
	}
}















//	public static String[] spli(String s){
//		String s1[]=new String[3];
//		int add=0;
//		if(s.length()%3==0) {
//			int div=s.length()/3;
//			for(int i=0;i<s.length();i+=div) {
//				String a=s.substring(i, i+div);
//				s1[add]=a;
//				add++;
//				
//			}
//		}
//		else if(s.length()%3==2) {
//			int j=0;
//			for(int i=0;i<3;i++) {
//				if(i==1) {
//					String a=s.substring(j, j+1);
//					s1[add]=a;
//					add++;
//					j++;
//					
//				}
//				else {
//					String a=s.substring(j, j+2);
//					s1[add]=a;
//					add++;
//					j+=2;
//				}
//			}
//		}
//		else {
//			int j=0;
//			for(int i=0;i<3;i++) {
//				if(i==1) {
//					String a=s.substring(j, j+2);
//					s1[add]=a;
//					add++;
//					j+=2;
//				}
//				else {
//					String a=s.substring(j, j+1);
//					s1[add]=a;
//					add++;
//					j++;
//				}
//			}
//			
//		}
//		return s1;
//		
//	}
//	public static void main(String[]args) {
//		String s1="john";
//		String s2="johny";
//		String s3="janardhan";
//		String sub1=s1.substring(0, 0);
////		String s11[]=spli(s1);
////		String s22[]=spli(s2);
////		String s33[]=spli(s3);
////		for(int i=0;i<3;i++){
////			System.out.println(s33[i]);
////			System.out.println(s11[i]+s22[i]+s33[i]);
////		}
//	}







//public static int fib(int data) {
//	if(data<=1) {
//		return data;
//	}
//	return fib(data-1)+fib(data-2);
//}
//public static void main(String[]args) {
//	System.out.println(fib(5));
//}



//public static void main(String[]args) {
//	Scanner sc=new Scanner(System.in);
//	int a=sc.nextInt(),b=sc.nextInt(),c=sc.nextInt();
//	int pin=0,max=0;
//	while(pin<100) {
//		int a1=a%10,b1=b%10,c1=c%10;
//		
//		a/=10;
//		b/=10;
//		c/=10;
//	}
//	System.out.println(pin*10+max);
//}