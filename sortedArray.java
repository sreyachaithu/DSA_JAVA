import java.util.*;
class sortedArray
{
public static void main(String args[])
{
int arr[]={8,1,5,2,0};
Arrays.sort(arr);
System.out.println(Arrays.toString(arr));
}
public static boolean sorted(int a[])
{
int n=a.length;
for(int i=1;i<n;i++)
{
if(a[i]>=a[i-1])
{
}
else
{
return false;
}}
return true;
}}
