package Searching;

public class LinearSearchExample {

    public static int search(int arr[], int target)
    {
        if(arr.length == 0)
            return -1;
        for(int i=0; i<arr.length; i++)
        {
            if(arr[i] == target)
                return i;
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {14,24,35,56,9,45,76,90};
        int flag = search(arr,76);
        if(flag==-1)
            System.out.println("Not found");
        else
            System.out.println("Found at index : "+flag);
    }
}
