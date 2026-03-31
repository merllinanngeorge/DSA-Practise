import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

public class KthLargetElement {

    public static int kthLargest(int[] nums, int k)
    {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int num : nums)
            maxHeap.add(num);
        int value = 0;
        while(k>0)
        {
            value = maxHeap.poll();
            k--;
        }
        return value;
    }
    public static void main(String[] args) {
        int input[] = {3,2,1,5,6,4};
        int k = 5;
        System.out.println(kthLargest(input,k));
    }
}
