import java.util.*;
class large
{
    public static int largestElem(int arr[])
    {
        int n=arr.length;
             int largest = arr[0];
             for(int i=0;i<n;i++)
        {
            if(arr[i]>largest)
            {
                largest=arr[i];
            }
        }
        return largest;
    }
    public static void main(String args[])
    {
        int a[]={1,4,6,8,910};
        System.out.println(largestElem(a));
    }
}
a