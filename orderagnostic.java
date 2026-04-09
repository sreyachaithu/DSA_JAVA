import java.util.*;
class orderagnostic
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
for(int i=0;i<n;i++)
{
for(int j=i+1;j<n;j++)
{
if(a[i]>a[j])
{
int t=a[i];
a[i]=a[j];
a[j]=t;
}}}
System.out.println("after the sorting:");
for(int i=0;i<n;i++)
{
System.out.println(a[i]+"");
}
for(int i=n-1;i>=0;i--)
{
System.out.println("reverse of an array:"+a[i]+"");
}}}
