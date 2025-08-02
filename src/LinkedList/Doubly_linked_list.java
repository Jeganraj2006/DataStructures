//package LinkedList;
//
//class Node {
//	int data;
//	Node prev;
//	Node next;
//
//	public Node(int data) {
//		this.data = data;
//		this.prev = null;
//		this.next = null;
//	}
//}
//
//class Method {
//	static Node head, tail = null;
//
//	public static void insertAtBeg(int data) {
//		Node newnode = new Node(data);
//		if (head == null) {
//			head = newnode;
//			tail = head;
//			return;
//		}
//		newnode.next = head;
//		head.prev = newnode;
//		head = newnode;
//	}
//
//	public static void insertAtEnd(int data) {
//		Node newnode = new Node(data);
//		if (head == null) {
//			head = newnode;
//			tail = head;
//			return;
//		}
//		tail.next = newnode;
//		newnode.prev = tail;
//		tail = newnode;
//	}
//
//	public static void insertAtPos(int data, int pos) {
//		Node newnode = new Node(data);
//		if (pos == 1) {
//			insertAtBeg(data);
//			return;
//		}
//		Node temp = head;
//		for (int i = 1; i < pos - 1; i++) {
//			temp = temp.next;
//		}
//		newnode.next = temp.next;
//		temp.next = newnode;
//		newnode.prev = temp;
//		newnode.next.prev = newnode;
//	}
//
//	public static void display() {
//		if (head == null) {
//			System.out.println("It is empty");
//		}
//		Node temp = head;
//		while (temp != tail) {
//			System.out.print(temp.data + " -> ");
//			temp = temp.next;
//		}
//		System.out.println("null");
//	}
//
//	public static void delAtBeg() {
//		if (head != null) {
//			head = head.next;
//			return;
//		}
//		System.out.println("It is empty");
//	}
//
//	public static void delAtPos(int pos) {
//		Node temp = head;
//		if (pos == 1) {
//			delAtBeg();
//			return;
//		}
//		int i;
//		for (i=1; i < pos - 1; i++) {
//			temp = temp.next;
//		}
//		
//		if(pos>i+1) {
//			System.out.println("Invalid Position");
//		}
//		if (temp.next.next != null) {
//			temp.next = temp.next.next;
//			temp.next.prev = temp;
//		}
//	}
//}
//
//public class Doubly_linked_list extends Method {
//	public static void main(String[] args) {
//		insertAtBeg(1);
//		insertAtBeg(2);
//		insertAtBeg(3);
//		insertAtBeg(4);
//		insertAtEnd(1);
//		insertAtEnd(2);
//		insertAtEnd(3);
//		insertAtEnd(4);
//		insertAtPos(0, 3);
//		insertAtPos(0, 5);
//		insertAtPos(0, 7);
//		insertAtPos(0, 9);
//		display();
//		delAtPos(3);
//		delAtPos(6);
//		delAtPos(11);
//		display();
//
//	}
//}
