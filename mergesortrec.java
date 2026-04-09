//mergesort using recursion
import java.util.*;
class mergesortrec
{
public static void main(String args[])
{
int a[]={5,4,3,2,1};
a=mergeSort(a);
System.out.println(Arrays.toString(a));
}

static int[] mergeSort(int a[])
{
if(a.length==1)
{
return a;
}
        int mid = a.length / 2;
        int[] left = mergeSort(Arrays.copyOfRange(a, 0, mid));
        int[] right = mergeSort(Arrays.copyOfRange(a, mid, a.length));
        return merge(left, right);
        }
private static int[] merge(int[] first,int[] second)
{
int[] mix=new int[first.length+second.length];
int i=0;
int j=0;
int k=0;
while(i<first.length && j<second.length)
{
if(first[i]<second[i])
{
mix[k]=first[i];
i++;
}
else
{
mix[k]=second[j];
j++;
}
k++;
}
while(i<first.length)
{
mix[k]=first[i];
i++;
k++;
}
while(j<second.length)
{
mix[k]=second[j];
j++;
k++;
}
return mix;
}}
/*

import java.util.*;

class mergesortrec {
    public static void main(String args[]) {
        int a[] = {5, 4, 3, 2, 1};
        a = mergeSort(a);
        System.out.println(Arrays.toString(a));
    }

    static int[] mergeSort(int a[]) {
        if (a.length == 1) {
            return a;
        }
        int mid = a.length / 2;
        int[] left = mergeSort(Arrays.copyOfRange(a, 0, mid));
        int[] right = mergeSort(Arrays.copyOfRange(a, mid, a.length));
        return merge(left, right);
    }

    private static int[] merge(int[] first, int[] second) {
        int[] mix = new int[first.length + second.length];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < first.length && j < second.length) {
            if (first[i] < second[j]) {
                mix[k] = first[i];
                i++;
            } else {
                mix[k] = second[j];
                j++;
            }
            k++;
        }

        while (i < first.length) {
            mix[k] = first[i];
            i++;
            k++;
        }

        while (j < second.length) {
            mix[k] = second[j];
            j++;
            k++;
        }

        return mix;
    }
}
*/
