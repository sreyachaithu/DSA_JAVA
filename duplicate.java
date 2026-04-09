import java.util.*;

class DuplicateElements {
    public static void main(String args[]) {
        int arr[] = {1, 1, 2, 2, 2, 3, 3};
        Arrays.sort(arr); // Sorting is necessary for this method to work
        int newLength = removeDuplicates(arr); // Call the method

        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < newLength; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static int removeDuplicates(int a[]) {
        int i = 0;
        int n = a.length;
        for (int j = 1; j < n; j++) {
            if (a[i] != a[j]) {
                i++;
                a[i] = a[j];
            }
        }
        return i + 1; // Length of the array with unique elements
    }
}

