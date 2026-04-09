//target arrayimport java.util.*;

class target
{
    public static void main(String args[])
    {
        // Initialize the array 'a'
        int[] a = {1, 4, 6, 4, 8, 4};

        // Call the method and store the result
        ArrayList<Integer> ans = findAllIndex(a, 4, 0, new ArrayList<>());

        // Print the result
        System.out.println(ans + " ");
    }

    static boolean find(int a[], int target, int index)
    {
        if (index == a.length)
        {
            return false;
        }

        return a[index] == target || find(a, target, index + 1);
    }

    static ArrayList<Integer> findAllIndex(int a[], int target, int index, ArrayList<Integer> list)
    {
        if (index == a.length)
        {
            return list;
        }

        if (a[index] == target)
        {
            list.add(index);
        }

        return findAllIndex(a, target, index + 1, list);
    }
}
//or include this also
 static ArrayList<Integer> findAllIndex(int a[], int target, int index, ArrayList<Integer> list)
    {
        if (index == a.length)
        {
            return list;
        }

        if (a[index] == target)
        {
            list.add(index);
        }

        return findAllIndex(a, target, index + 1, list);
    }
}
