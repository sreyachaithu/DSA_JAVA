//largest element in array
import java.util.*;
class large
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int n,i;
System.out.println("enter the size");
n=sc.nextInt();
int a[]=new int[n];
System.out.println("enter the elements in an array:");
for(i=0;i<n;i++)
{
a[i]=sc.nextInt();
}
int largest=a[0];
for(i=0;i<n;i++)
{
if(a[i]>largest)
{
largest=a[i];
}}
System.out.println("after find the largest element in an array:");
System.out.println(largest);
}}
//second largest element in array

