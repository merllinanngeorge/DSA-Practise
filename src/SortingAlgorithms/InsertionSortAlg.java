package SortingAlgorithms;

import java.util.Arrays;

public class InsertionSortAlg {

    public static void insertionSort(int[] nums)
    {
        for(int i=0; i<nums.length; i++)
        {
            int j = i;
            while(j>0 && nums[j-1] > nums[j])
            {
                int temp = nums[j];
                nums[j] = nums[j-1];
                nums[j-1] = temp;
                j--;
            }
        }
    }

    public static void main(String[] args) {
        int nums[] = {3,5,1,2,6,4};

        System.out.println("Before applying insertion sort: "+ Arrays.toString(nums));

        InsertionSortAlg.insertionSort(nums);

        System.out.println("After applying insertion sort: "+ Arrays.toString(nums));
    }
}
