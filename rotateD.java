import java.util.*;

class rotateD {
    public static void main(String args[]) {
        int a[] = {-1,-100,3,99};
        int d = 2;
        rotate(a, a.length, d);
        System.out.println(Arrays.toString(a));
    }

    public static void rotate(int arr[], int n, int d) {
        reverse(arr, 0, d - 1);
        reverse(arr, d, n - 1);
        reverse(arr, 0, n - 1);
    }

    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}

