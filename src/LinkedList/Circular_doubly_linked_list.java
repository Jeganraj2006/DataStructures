package LinkedList;

class node {
	int data;
	node next, prev;

	node(int data) {
		this.data = data;
		this.next = null;
		this.prev = null;
	}
}

class CircularDoublyMethod {
	static node head, tail = null;

	public static void AtBeg(int data) {
		node newnode = new node(data);
		if (head == null) {
			head = newnode;
			tail = newnode;
			tail.next = newnode;
			head.prev = newnode;
			return;
		}
		newnode.next = head;
		newnode.prev = tail;
		head.prev = newnode;
		head = newnode;
		tail.next = head;
	}
	
	public static void AtEnd(int data) {
		node newnode = new node(data);
		if (head == null) {
			head = newnode;
			tail = newnode;
			tail.next = newnode;
			head.prev = newnode;
			return;
		}
		newnode.next = head;
		newnode.prev = tail;
		head.prev = newnode;
		tail.next= newnode;
		tail=newnode;
	}
	public static void DelAtBeg() {
		if (head==null) {
			System.out.println("Node is empty");
			return;
		}
		head=head.next;
		tail.next=head;
		head.prev=tail;
	}
	
	public static void DelAtEnd() {
		if (head==null) {
			System.out.println("Node is empty");
			return;
		}
		tail.prev.next=head;
		head.prev=tail.prev;
	}

	public static void display() {
		if (head == null) {
			System.out.println("It is null");
			return;
		}
		node temp = head;
		do {
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		} while (temp != head);
		System.out.println("Back to Head");
	}
}

public class Circular_doubly_linked_list extends CircularDoublyMethod {
	public static void main(String[] args) {
		AtBeg(10);
		AtBeg(9);
		AtBeg(8);
		AtEnd(11);
		AtEnd(14);
		AtEnd(15);
		display();
		DelAtBeg();
		display();
		DelAtEnd();
		display();

	}
}
