import java.util.*;
class movezerosright{
    public static void main(String args[])
    {
        int arr[]={1,0,2,3,2,0,0,4,5,1};
        removeZeros(arr);
        System.out.println(Arrays.toString(arr));

    }
    public static void removeZeros(int a[]) {
        int n = a.length;
        int j = -1;

        // Find the index of the first 0
        for (int i = 0; i < n; i++) {
            if (a[i] == 0) {
                j = i;
                break;
            }
        }

        if (j == -1) return;  // No zero found

        // Move non-zero elements forward, and push zeros to the end
        for (int i = j + 1; i < n; i++) {
            if (a[i] != 0) {
                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
                j++;
            }
        }
    }
}
