package Array;

public class ReverseArrayInGroups {
    public static void  reverseArrayInGroups(int[] arr, int k){
        int n = arr.length;
        for(int i=0; i<n; i += k)
        {
            int left = i;
            int right = Math.min(i+k-1, n-1);
            while(left < right){
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        reverseArrayInGroups(arr, 3);
        for(int i : arr)
            System.out.print(i + " ");
    }
}
