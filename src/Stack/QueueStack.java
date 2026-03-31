package Stack;

import java.util.LinkedList;
import java.util.Queue;

public class QueueStack {
    Queue<Integer> q = new LinkedList<>();

    public void push(int x)
    {
        int size = q.size();
        q.add(x);
        for(int i=0; i<size; i++)
        {
            q.add(q.poll());
        }
    }

    public int pop()
    {
        if(q.isEmpty())
            return -1;
        int value = q.peek();
        q.poll();
        return value;
    }

    public int top()
    {
        if(q.isEmpty())
            return -1;
        return q.peek();
    }

    public boolean isEmpty()
    {
        return q.isEmpty();
    }

    public static void main(String[] args) {
        QueueStack qs = new QueueStack();

        qs.push(10);
        qs.push(20);
        qs.push(30);
        qs.push(40);

        System.out.println(qs.top());
    }
}
