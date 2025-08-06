//package Non_Linear_linked_list;
//import java.util.LinkedList;
//import java.util.Queue;
//
//class Tnode{
//	int data;
//	Tnode left,right;
//	public Tnode(int data) {
//		this.data=data;
//		left=right=null;
//	}
//}
//
//class Ascii{
//	static Tnode root;
//	public static void insert(int data) {
//		Tnode node=new Tnode(data);
//		if(root==null) {
//			root=node;
//			return;
//		}
//		Queue<Tnode>track=new LinkedList<>();
//		track.add(root);
//		while(!track.isEmpty()) {
//			Tnode current=track.poll();
//			if(current.left==null) {
//				current.left=node;
//				break;
//			}else {
//				track.add(current.left);
//			}
//			if(current.right==null) {
//				current.right=node;
//				break;
//			}
//			else {
//				track.add(current.right);
//			}
//		}
//	}
//	public static void preorder(Tnode root) {
//		if(root!=null) {
//			System.out.print(root.data+" ");
//			preorder(root.left);
//			preorder(root.right);
//		}
//	}
//	public static void inorder(Tnode root) {
//		if(root!=null) {
//			inorder(root.left);
//			System.out.print(root.data+" ");
//			inorder(root.right);
//		}
//	}
//	public static void postorder(Tnode root) {
//		if(root!=null) {
//			inorder(root.left);
//			inorder(root.right);
//			System.out.print(root.data+" ");
//		}
//	}
//	public static boolean search(Tnode root,int data) {
//		if(root!=null) {
//			if(root.data==data) {
//				return true;
//			}
//			return search(root.left,data) || search(root.right,data);
//		}
//		return false;
//	}
//}
//
//public class Binary_Tree extends Ascii{
//	public static void main(String[]args) {	
//		insert(15);
//		insert(8);
//		insert(20);
//		insert(12);
//		insert(6);
//		insert(4);
//		insert(16);
//		
//		preorder(root);
//		System.out.println();
//		postorder(root);
//		System.out.println();
//		inorder(root);
//		System.out.println(search(root,12));
//	}
//}
