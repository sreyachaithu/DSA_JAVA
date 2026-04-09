import java.util.*;
class Solution
{
public static void main(String args[])
{
int a[]={1,2,3,4,5,6};
int rotated[]= leftRotate(a);  // Correct usage
System.out.println(Arrays.toString(rotated));
}
public static int[] leftRotate(int arr[])
{
int n=arr.length;
int temp=arr[0];
for(int i=1;i<n;i++)
{
arr[i-1]=arr[i];
}
arr[n-1]=temp;

return arr;
}}
