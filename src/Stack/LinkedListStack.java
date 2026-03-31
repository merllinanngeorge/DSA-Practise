package Stack;

public class LinkedListStack {
    Node head;
    int size;


    class Node{
        private int data;
        private Node next;

        public Node(int data)
        {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    public LinkedListStack()
    {
        head = null;
        size = 0;
    }

    public void push(int data)
    {
        Node node = new Node(data);
        node.next = head;
        head = node;
        size++;
    }

    public int pop(){
        if(head == null)
            System.out.println("stack underflow");
        int value = head.data;
        head = head.next;
        return value;
    }

    public void display()
    {
        Node curNode = head;
        while(curNode != null)
        {
            System.out.print(curNode.data+" ");
            curNode = curNode.next;
        }
        System.out.println();
    }

    public int top()
    {
        return head.data;
    }

    public static void main(String[] args) {
        LinkedListStack lls = new LinkedListStack();
        lls.push(10);
        lls.push(20);
        lls.push(30);
        lls.push(40);
        lls.push(50);

        lls.display();

        System.out.println(lls.pop());

        System.out.println(lls.top());

        lls.display();
    }
}
