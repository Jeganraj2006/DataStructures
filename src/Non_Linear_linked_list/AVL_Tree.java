package Non_Linear_linked_list;

class Anode {
	int data, height;
	Anode right, left;

	public Anode(int data) {
		this.data = data;
		height = 1;
		left = right = null;
	}
}

public class AVL_Tree {
	static Anode root;

	static Anode createnode(int data) {
		return new Anode(data);
	}

	public static int height(Anode node) {
		return node == null ? 0 : node.height;
	}

	public static int balance(Anode root) {
		return root==null?0:height(root.left) -height(root.right);
	}
	
	public static Anode rightrotate(Anode y) {
		Anode x=y.left;
		Anode t2=x.right;
		x.right=y;
		y.left=t2;
		y.height=Math.max(height(y.left),height(y.right))+1;
		x.height=Math.max(height(x.left),height(x.right))+1;
		
		return x;
	}
	
	public static Anode leftrotate(Anode x) {
		Anode y=x.right;
		Anode t2=y.left;
		y.left=x;
		x.right=t2;
		x.height=Math.max(height(x.left),height(x.right))+1;
		y.height=Math.max(height(y.left),height(y.right))+1;
		
		return y;
	}
	
	public static Anode insert(Anode root, int data) {
		if (root == null)
			return createnode(data);
		
		if(data<root.data) {
			root.left=insert(root.left,data);
		}
		else if(data>root.data) {
			root.right=insert(root.right,data);
			
		}else return root;
		
		root.height=1+Math.max(height(root.left),height(root.right));
		
		int bal=balance(root);
		
		//LL
		if (bal>1 && data<root.left.data) {
			return rightrotate(root);
		}
		//RR
		if (bal<-1 && data>root.right.data) {
			return leftrotate(root);
		}
		//LR
		if(bal>1 && data>root.left.data) {
			root.left=leftrotate(root.left);
			return rightrotate(root);
		}
		//RL
		if(bal<-1 && data<root.right.data) {
			root.right=rightrotate(root.right);
			return leftrotate(root);
		}
		
		return root;
	}
	public static void inorder(Anode root) {
		if(root!=null) {
			inorder(root.left);
			System.out.print(root.data+" ");
			inorder(root.right);
		}
	}
	public static void preorder(Anode root) {
		if(root!=null) {
			System.out.print(root.data+" ");
			preorder(root.left);
			preorder(root.right);
		}
	}
	public static void postorder(Anode root) {
		if(root!=null) {
			postorder(root.left);
			postorder(root.right);
			System.out.print(root.data+" ");
		}
	}

	public static void insertAnode(int data) {
		root = insert(root, data);
	}

	public static void main(String[] args) {
		insertAnode(50);
		insertAnode(35);
		insertAnode(62);
		insertAnode(12);
		insertAnode(70);
		System.out.println("inorder");
		inorder(root);
		System.out.println();
		System.out.println("Preorder");
		preorder(root);	
		System.out.println();
		System.out.println("Postorder");
		postorder(root);	
	}

}
