//bubblesort algorithm tc->bc:O(n) wc:O(n*n)
import java.util.*;
class bubblesort
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the size:");
int n=sc.nextInt();
int a[]=new int[n];
System.out.println("enter the elements:");
for(int i=0;i<n;i++)
{
a[i]=sc.nextInt();
}
for(int i=0;i<n-1;i++)
{
for(int j=0;j<n-i-1;j++)
{
if(a[j]>a[j+1])
{
int temp=a[j];
a[j]=a[j+1];
a[j+1]=temp;
}
}
}
System.out.println("after sort the elements using bubblesort algorithm:");
for(int i=0;i<n;i++)
{
System.out.println("sortarray:"+a[i]+" ");
}}}
