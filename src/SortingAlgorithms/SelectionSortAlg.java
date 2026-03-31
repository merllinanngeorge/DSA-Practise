package SortingAlgorithms;

import java.util.Arrays;

public class SelectionSortAlg {

    public static void selectionSort(int[] nums)
    {
        for(int i=0; i< nums.length - 1; i++)
        {
            int minIndex = i;
            for(int j=i+1; j < nums.length; j++)
            {
                if(nums[minIndex] > nums[j])
                    minIndex = j;
            }
            if(minIndex != i)
            {
                int temp = nums[i];
                nums[i] = nums[minIndex];
                nums[minIndex] = temp;
            }
        }
    }

    public static void main(String[] args) {
        int nums[] = {3,5,1,2,6,4};

        System.out.println("Before applying selection sort: "+ Arrays.toString(nums));

        SelectionSortAlg.selectionSort(nums);

        System.out.println("After applying selection sort: "+ Arrays.toString(nums));

    }
}
