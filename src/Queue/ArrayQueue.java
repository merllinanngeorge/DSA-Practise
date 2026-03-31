package Queue;

public class ArrayQueue {
    int[] arr;
    int start, end;
    int currSize, maxSize;

    public ArrayQueue()
    {
        arr = new int[10];
        start = end = -1;
        currSize = 0;
        maxSize = 10;
    }

    public void push(int num)
    {
        if(currSize == maxSize) {
            System.out.println("Queue is full");
            return;
        }
        if(end == -1)
        {
            start = 0;
            end = 0;
        }
        else {
            end = (end + 1) % maxSize;
        }
        arr[end] = num;
        currSize++;
    }

    public int pop()
    {
        if(end == -1)
        {
            System.out.println("Queue is empty");
            return -1;
        }
        int value = arr[start];
        if(currSize == 1)
        {
            start = -1;
            end = -1;
        }
        else {
            start = (start + 1) % maxSize;
        }
        currSize--;
        return value;
    }

    public int peek()
    {
        if(start == -1)
        {
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[start];
    }

    public boolean isEmpty()
    {
        return currSize == 0;
    }

    public static void main(String[] args) {
        ArrayQueue aq = new ArrayQueue();

        aq.push(10);
        aq.push(20);
        aq.push(30);
        aq.push(40);

        System.out.println(aq.pop());
        System.out.println(aq.peek());
    }
}
