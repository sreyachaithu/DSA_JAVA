import java.util.*;

class MergeInterval {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of intervals:");
        int n = sc.nextInt();
        int arr[][] = new int[n][2];

        System.out.println("Enter the intervals (start end):");
        for (int i = 0; i < n; i++) {
            arr[i][0] = sc.nextInt();
            arr[i][1] = sc.nextInt();
        }

        // Sort intervals by start time
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> ans = new ArrayList<>();

        for (int[] interval : arr) {
            if (ans.isEmpty() || ans.get(ans.size() - 1)[1] < interval[0]) {
                ans.add(interval);
            } else {
                // Merge intervals
                ans.get(ans.size() - 1)[1] = Math.max(ans.get(ans.size() - 1)[1], interval[1]);
            }
        }

        System.out.println("Merged intervals:");
        for (int[] a : ans) {
            System.out.println(a[0] + " " + a[1]);
        }
    }
}

