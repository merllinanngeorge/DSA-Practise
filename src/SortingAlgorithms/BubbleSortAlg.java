package SortingAlgorithms;

import java.util.Arrays;

public class BubbleSortAlg {

    public static void bubblesort(int[] nums)
    {
        int n = nums.length;
        for(int i=n-1; i>=0; i--)
        {
            boolean isSwapped = false;
            for(int j=0; j<i; j++)
            {
                if(nums[j] > nums[j+1])
                {
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                    isSwapped = true;
                }
            }
            if(!isSwapped)
                break;
        }
    }

    public static void main(String[] args) {
        int[] nums = {7,5,6,1,3,2};
        System.out.println("Array before sorting using bubble sort: "+ Arrays.toString(nums));

        bubblesort(nums);

        System.out.println("Array after sorting using bubble sort: "+ Arrays.toString(nums));
    }
}
