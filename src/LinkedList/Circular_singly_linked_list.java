//package LinkedList;
//
//class Node {
//	int data;
//	Node next;
//
//	public Node(int data) {
//		this.data = data;
//		this.next = null;
//	}
//}
//
//class Method {
//	static Node head,tail = null;
//
//	public static void insertAtBeg(int data) {
//		Node newnode = new Node(data);
//		if (head == null) {
//			head = newnode;
//			tail=head;
//			tail.next=newnode;
//			return;
//		}
//		newnode.next = head;
//		head = newnode;
//		tail.next=newnode;
//		display();
//	}
//
//	public static void insertAtEnd(int data) {
//		Node newnode = new Node(data);
//		if (head == null) {
//			head = newnode;
//			tail=head;
//			tail.next=newnode;
//			return;
//		}
//		tail.next=newnode;
//		tail=newnode;
//		tail.next=head;
//		display();
//	}
//
//	public static void atPos(int data, int pos) {
//		if (head == null & pos > 1) {
//			System.out.println("Invalid Position");
//			return;
//		}
//		if(pos==1) {
//			display();
//			insertAtBeg(data);
//			display();
//			return;
//		}
//		Node newnode = new Node(data);
//		Node temp = head;
//		int i;
//		for(i=1;i<pos;i++) {
//			
//		}
////		while (temp.next != null & count!= pos) {
////			count++;
////			temp = temp.next;
////		}
////		if(pos==count & temp.next==null) {
////			display();
////			System.out.println(temp.data);
////			temp.next=newnode;
////			display();
////			return;
////		}
////		if(pos!=count) {
////			display();
////			System.out.println(data+" "+ pos+" "+count+" Invalid Position");	
////			return;
////		}
////		newnode.next = temp.next;
////		temp.next = newnode;
////		display();
//	}
//	
//	public static void delAtBeg() {
//		Node temp=head;
//		tail.next=head.next;
//		head=head.next;
//		temp.next=null;
//	}
//	
//	public static void delAtEnd() {
//		Node temp=head;
//		while(temp.next.next!=null) {
//			temp=temp.next;
//		}
//		temp.next=head;
//	}
//	
//	public static void delAtPos(int pos) {
//		Node temp=head;
//		int count=1;
//		while (count!= pos) {
//			count++;
//			temp = temp.next;
//		}
//		if(temp.next.next!=null) {
//			temp.next=temp.next.next;
//			return;
//		}
//		temp.next=head;
//	}
//	
//	public static void display() {
//		if (head == null) {
//			System.out.println("The Linkes list is Empty");
//		}
//		Node temp = head;
//		while (temp !=tail) {
//			System.out.print(temp.data + " -> ");
//			temp = temp.next;
//		}
//		System.out.print(tail.data+" -> "+"null"+"\n");
//	}
//
//}
//
//public class Circular_singly_linked_list extends Method {
//	public static void main(String[] args) {
//		insertAtBeg(4);
//		insertAtBeg(3);
//		insertAtEnd(5);
//		insertAtEnd(8);
//		atPos(0, 1);
//		atPos(10000, 6);
//		atPos(1000,5);
//		atPos(100, 5);
//		delAtBeg();
//		delAtEnd();
//		delAtPos(5);
//		delAtPos(5);
//		display();
//
//	}
//}
