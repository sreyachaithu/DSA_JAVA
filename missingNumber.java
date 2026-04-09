import java.util.*;
class missingNumber{
    public static int missingNumberArr(int arr[])
    {
       int n=arr.length;
       int actualsum=n*(n+1)/2;
       int sum=0;
       for(int num:arr)
       {
        sum+=actualsum;
       }
       return actualsum-sum;
    }
    public static void main(String args[])
    {
        int a[]={1,2,4,5};
        System.out.println(missingNumberArr(a));
    }
}