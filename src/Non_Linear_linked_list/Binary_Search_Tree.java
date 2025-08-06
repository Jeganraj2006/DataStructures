package Non_Linear_linked_list;
class BST{
	int data;
	BST left,right;
	public BST(int data) {
		this.data=data;
		left=right=null;
	}
}

class BinarySearchMethod{
	static BST root;
	public static void insert(int data) {
		BST node=new BST(data);
		if(root==null) root=node;
		else {
			BST current= root;
			while(true) {
				if(current.data>data) {
					if(current.left==null) {
						current.left=node;
						break;
					}
					current=current.left;
				}else {
					if(current.right==null) {
						current.right=node;
						break;
					}
					current=current.right;
				}
			}
		}
	}
	public static void inorder(BST temp) {
		if(temp==null)return;
		inorder(temp.left);
		System.out.print(temp.data+" ");
		inorder(temp.right);
	}
	public static void preorder(BST temp) {
		if(temp==null)return;
		System.out.print(temp.data+" ");
		preorder(temp.left);
		preorder(temp.right);
	}
	public static void postorder(BST temp) {
		if(temp==null)return;
		postorder(temp.left);
		postorder(temp.right);
		System.out.print(temp.data+" ");
	}
	public static boolean search(int data) {
		BST current=root;
		while(true) {
			if(current.data==data) {
				return true;
			}
			if(current.data>data) {
				if(current.left==null) {
					return false;
				}
				current=current.left;
			}
			else{
				if(current.right==null) {
					return false;
				}
				current=current.right;
			}
		}
	}
}

public class Binary_Search_Tree extends BinarySearchMethod{
	public static void main(String[]args) {
		insert(26);
		insert(22);
		insert(120);
		insert(70);
		insert(7);
		insert(11);
		insert(6);
		System.out.println("Inorder");
		inorder(root);
		System.out.println();
		System.out.println("Preorder");
		preorder(root);
		System.out.println();
		System.out.println("Postorder");
		postorder(root);
		System.out.println();
		System.out.println(search(22));
	}
}
