package LinkedList;

class SNode {
    int data;
    SNode next;

    public SNode(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Stack_rep {
    static SNode top = null;
    static int count = -1;

    public static void push(int data) {
        SNode node = new SNode(data);
        node.next = top;  
        top = node;   
        count++;
    }

    public static void pop() {
        if (count == -1 || top == null) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Popped: " + top.data);
        top = top.next;
        count--;
    }

    public static void peek() {
        if (count == -1 || top == null) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Top element is: " + top.data);
    }

    public static void display() {
        if (count == -1 || top == null) {
            System.out.println("Stack is empty");
            return;
        }
        SNode temp = top;
        System.out.print("Stack elements: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        push(10);
        push(20);
        push(30);
        display();  
        peek();      
        pop();       
        display(); 
        pop();      
        pop();       
        pop(); 
    }
}
