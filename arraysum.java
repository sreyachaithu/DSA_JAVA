//sum of an array and after the sum it is in the sorted order
import java.util.*;
class arraysum
{
public static void main(String args[])
{
int sum=0;
Scanner sc=new Scanner(System.in);
System.out.println("enter the size:");
int n=sc.nextInt();
int arr[]=new int[n];
System.out.println("enter the elements:");
for(int i=0;i<n;i++)
{
arr[i]=sc.nextInt();
}
for(int i=0;i<n;i++)
{
sum=sum+arr[i];
}
System.out.println("sum:"+sum+"");

//System.out.println("after the sum sort an array:");
for(int i=0;i<n;i++)
{
for(int j=i+1;j<n;j++)
{
if(arr[i]>arr[j])
{
int temp=arr[i];
arr[i]=arr[j];
arr[j]=temp;
}}}
for(int i=0;i<n;i++)
{
System.out.println("arraysort:"+arr[i]+" ");
}}}

