package LinkedList;

class Qnode {
	int data;
	Qnode next;

	public Qnode(int data) {
		this.data = data;
		this.next = null;
	}
}

class QueueMethod{
	static Qnode head,tail=null;
//	static int count=
	 public static void enqueue(int data) {
		 Qnode newnode=new Qnode(data);
		 if(head==null) {
			 head=newnode;
			 tail=newnode;
			 return;
		 }
		 newnode.next=head;
		 head=newnode;
	 }

	 public static void dequeue() {
		 if(head==null) {
			 System.out.println("Queue is empty");
			 return;
		 }
		 if(head.next!=null) {
			 head=head.next;
			 return;
		 }
	 }
	 public static void display() {
		 if (head==null) {
			 System.out.println("Queue is empty");
			 return;
		 }
		 Qnode temp=head;
		 while(temp!=null) {
			 System.out.print(temp.data+" -> ");
			 temp=temp.next;
		 }
		 System.out.println("null");
	 }
}
public class Queue_imp extends QueueMethod{
	public static void main(String[]args) {
		enqueue(1);
		enqueue(2);
		enqueue(3);
		enqueue(4);
		enqueue(5);
		display();
		dequeue();
		dequeue();
		display();
		
	}
}
