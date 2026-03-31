package LinkedList;

import java.util.Stack;

public class LL {
    Node head;
    private int size;

    public LL() {
        this.size = 0;
        this.head = null;
    }

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    public void addFirst(int data) {
        Node newNode = new Node(data);
        if(head == null) {
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int data)
    {
        Node node = new Node(data);
        if(head == null)
        {
            head = node;
            return;
        }
        Node curNode = head;
        while(curNode.next != null)
        {
            curNode = curNode.next;
        }
        curNode.next = node;
    }

    public void addAtPosition(int data, int k) {
        if(k<1 || k>size+1) {
            System.out.println("Invalid position");
            return;
        }
        if(k==1) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node curNode = head;
        for(int i=1; i<k-1; i++) {
            curNode = curNode.next;
        }
        newNode.next = curNode.next;
        curNode.next = newNode;
        size++;
    }

    public void print() {
        Node curNode = head;
        if(head == null) {
            System.out.println("List is empty");
            return;
        }
        while(curNode != null) {
            System.out.print(curNode.data + " -> ");
            curNode = curNode.next;
        }
        System.out.print("NULL\n");
    }

    public void deleteFirst() {
        if(head == null) {
            System.out.println("List is empty");
        }
        size--;
        head = head.next;
    }

    public void deleteLast() {
        if(head == null) {
            System.out.println("List is empty");
            return;
        }
        size--;
        if(head.next == null) {
            head = null;
            return;
        }
        Node curNode = head;
        while(curNode.next.next != null) {
            curNode = curNode.next;
        }
        curNode.next = null;
    }

    public void reverseLL()
    {
        if(head == null || head.next == null )
            return;
        Node prevNode = head;
        Node curNode = head.next;

        while(curNode != null)
        {
            Node nextNode = curNode.next;
            curNode.next = prevNode;

            prevNode = curNode;
            curNode = nextNode;
        }
        head.next = null;
        head = prevNode;
    }

    public void deleteNode(int k) {
        if(head == null) {
            System.out.println("List is empty");
            return;
        }
        if(k<1 || k>size)
        {
            System.out.println("Invalid input");
            return;
        }
        if(k==1)
        {
            head = head.next;
            size--;
            return;
        }
        Node curNode = head;
        for(int i=1; i<k-1; i++)
            curNode = curNode.next;
        curNode.next = curNode.next.next;
        size--;
    }

    public int getSize() {
        return size;
    }

    public boolean checkPalindrome()
    {
        if(head == null || head.next == null)
            return true;
        Stack<Integer> list = new Stack<>();
        Node curNode = head;
        while(curNode != null)
        {
            list.push(curNode.data);
            curNode = curNode.next;
        }
        Node temp = head;
        while(temp != null)
        {
            int c = list.pop();
            if( c != temp.data)
                return false;
            temp = temp.next;
        }
        return true;
    }

    public static void main(String[] args) {
        LL list = new LL();
        list.addLast(1);
        list.print();

    }
}
