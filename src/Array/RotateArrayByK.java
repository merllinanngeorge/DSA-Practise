package Array;

public class RotateArrayByK {
    public static void reverse(int[] arr, int start, int end) {
        while(start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void leftRotate(int[] nums, int k) {
        if(k == 0)
            return;
        int n = nums.length;
        k %= n;
        reverse(nums,0,k-1);
        reverse(nums,k,n-1);
        reverse(nums,0,n-1);
    }

    public static void rightRotate(int[] nums, int k) {
        if(k == 0)
            return;
        int n = nums.length;
        k %= n;
        reverse(nums,0,n-1);
        reverse(nums,0,k-1);
        reverse(nums,k,n-1);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        for(int num : arr)
            System.out.print(num + " ");
        System.out.println();
        leftRotate(arr,3);
        for(int num : arr)
            System.out.print(num + " ");
        System.out.println();
        rightRotate(arr,4);
        for(int num : arr)
            System.out.print(num + " ");
        System.out.println();

    }


}
