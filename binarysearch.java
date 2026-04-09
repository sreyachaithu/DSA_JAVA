import java.util.*;
class binarysearch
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
 System.out.println("enter the key:");
 int key=sc.nextInt();
for(int i=0;i<n;i++)
{
  for(int j=i+1;j<n;j++)
   {
    if(a[i]>a[j])
     {
      int temp=a[i];
      a[i]=a[j];   
      a[j]=temp;
      }
   }
 }
 System.out.println("sorted array:");
 for(int i=0;i<n;i++)
 {
 System.out.println(a[i]+"");
 }
 int mid,high=n-1,low=0;
 while(low<=high)
 {
 mid=(low+high)/2;
 if(key==a[mid])
 {
 System.out.println("index val:"+mid+"");
 break;
 }
 else if(key>a[mid])
 {
 low=mid+1;
 }
 else if(key<a[mid])
 {
 high=mid-1;
 }
 else
 System.out.println("not found:");  
 }
 }
 }
