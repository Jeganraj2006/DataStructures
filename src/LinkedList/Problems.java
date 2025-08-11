package LinkedList;
import java.util.*;
public class Problems {
	static List<List<Integer>> aI=new ArrayList<>();
	public Problems(int verticles) {
		for (int i=0;i<verticles;i++) {
			aI.add(new ArrayList<Integer>());
			
		}
	}
	public static void insert(int src,int des) {
		aI.get(src).add(des);
		aI.get(des).add(src);
		}
 public static void display() {
 int k=0;
 for (List<Integer>i:aI) {
	 System.out.println(k++ +"--->"+i);
 } }
 public static void main(String[]args) {
	 Problems  as=new  Problems(5);
	 insert(0,1);
	 insert(0,2);
	 insert(2,1);
	 insert(2,3);
	 insert(3,3);
	 insert(4,1);
	
	 display();
 }
}














//package LinkedList;
//import java.util.*;
//public class Problems {
//	public static void main(String[]args) {
//		int arr[][]= {{2,7,6},{9,5,1},{4,3,8}};
//		int row=0,col=0,dig=0;
//		boolean con=false;
//		for(int i=0;i<arr.length;i++) {
//			dig+=arr[i][i];
//		}
//		for(int i=0;i<arr.length;i++) {
//			row=col=0;
//			for(int j=0;j<arr.length;j++) {
//				row+=arr[i][j];
//				col+=arr[i][j];
//			}
//			if(row==col && col==dig) {
//				con=true;
//			}
//			else {
//				System.out.println(false);
//				break;
//			}
//		}
//		if(con) System.out.println(true);
//		System.out.println(row+" "+col+" "+dig);
//		
//	}
//}



//		int arr[][]= {{1,2,3},{1,2,3},{1,2,3}};
//		for(int i=0;i<arr.length;i++) {
//			for(int j=i+1;j<arr.length;j++) {
//					int temp=arr[i][j];
//					arr[i][j]=arr[j][i];
//					arr[j][i]=temp;
////				System.out.print(arr[i][j]+" ");
//			}//System.out.println();
//			
//		}
//		for(int i=0;i<arr.length;i++) {
//			for(int j=0;j<arr.length;j++) {
//				System.out.print(arr[i][j]+" ");
//			}System.out.println();
//			
//		}








//		int arr[]= {14,5,7,23,6};
//		List<Integer> li=new LinkedList<>();
//		int sum=0;
//		for (int data:arr) {
//			sum=0;
//			for(int i=2;i<data/2;i++) {
//				if(data%i==0) {
//					sum+=data;
//					break;
//				}
//			}if(sum==0) li.add(data);
//		}int fact=0,tsum=0;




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