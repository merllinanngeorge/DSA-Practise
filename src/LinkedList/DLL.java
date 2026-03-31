package LinkedList;

public class DLL {
    Node head;
    Node tail;
    int size;

    public DLL() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    private class Node {
        Node prev;
        Node next;
        int data;

        public Node(int data) {
            this.data = data;
            prev = null;
            next = null;
            size++;
        }
    }

    public void display()
    {
        if(head == null)
            System.out.println("List is empty");
        Node curNode = head;
        while(curNode != null)
        {
            System.out.print(curNode.data+" -> ");
            curNode = curNode.next;
        }
        System.out.print("NULL\n");
    }

    public void addFirst(int data) {
        Node node = new Node(data);
        if (head == null)
        {
            head = tail = node;
            return;
        }
            node.next = head;
            head.prev = node;
            head = node;
    }

    public void addLast(int data)
    {
        Node node = new Node(data);
        if(tail == null)
        {
            head = tail = node;
            return;
        }
        node.prev = tail;
        tail.next = node;
        tail = node;
    }

    public void addAtPosition(int data, int pos)
    {
        if(pos<1  || pos>size+1 ) {
            System.out.println("Invalid postion");
            return;
        }
        Node node = new Node(data);
        if(pos == 1)
        {
            addFirst(data);
            return;
        }
         if(pos == size)
         {
             addLast(data);
             return;
         }
         Node curNode = head;
         for(int i=1; i<pos-1; i++)
         {
             curNode = curNode.next;
         }
         node.next = curNode.next;
         curNode.next.prev = node;
         node.prev = curNode;
         curNode.next = node;
    }

    public void arrayToList(int[] arr)
    {
        if(arr.length == 0) {
            System.out.println("Array is empty");
            return;
        }
        for(int i=0; i<arr.length; i++)
        {
            addLast(arr[i]);
        }
    }

    public int getSize()
    {
        return size;
    }

    public static void main(String[] args) {
        DLL list = new DLL();

        int arr[] = {10,20,30,40};
        list.arrayToList(arr);

        list.display();
    }
}
