package Searching;

public class RecursiveBinarySearch {
    public static boolean recursiveBinarySearch(int[] arr, int left, int right, int target)
    {
        if(left > right)
            return false;
        int mid = (left + right) / 2;
        if(arr[mid] == target)
            return true;
        else if(target < arr[mid])
           return recursiveBinarySearch(arr,left,mid-1,target);
        else
            return recursiveBinarySearch(arr,mid+1,right,target);
    }

    public static boolean binarySearch(int[] arr, int target)
    {
        return recursiveBinarySearch(arr, 0, arr.length - 1, target);
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        int target = 9;
        boolean flag = binarySearch(arr, target);
        System.out.println("target found: "+flag);
    }
}
