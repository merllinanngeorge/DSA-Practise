package Stack;

public class ArrayStack {
    private int[] stackArray;
    private int capacity;
    private int topIndex;

    public ArrayStack(int size)
    {
        this.capacity = size;
        stackArray = new int[capacity];
        topIndex = -1;
    }

    public ArrayStack()
    {
        this(1000);
    }

    public void push(int data)
    {
        if(isFull())
        {
            System.out.println("Stack overflow");
            return;
        }
        stackArray[++topIndex] = data;
    }

    public int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }
        return stackArray[topIndex--];
    }

    public boolean isEmpty()
    {
        if(topIndex == -1)
            return true;
        else
            return false;
    }

    public boolean isFull()
    {
        if(topIndex >= capacity - 1)
            return true;
        else
            return false;
    }

    public int top()
    {
        return stackArray[topIndex];
    }

    public static void main(String[] args) {
        ArrayStack as = new ArrayStack(6);

        System.out.println(as.isEmpty());
        System.out.println(as.pop());
        as.push(10);
        as.push(20);
        as.push(30);
        as.push(40);
        as.push(50);
        as.push(60);

        System.out.println(as.isFull());

        as.push(70);

        System.out.println(as.top());
        System.out.println(as.pop());

        System.out.println(as.top());
    }
}
