/*import java.util.*;
class min
{
public static void main(String args[])
{
int a[]={18,12,-7,3,14,28};
System.out.println(min(a));
}
static int min(int a[])
{
int ans=a[0];
for(int i=1;i<a.length;i++)
{
if(a[i]<ans)
{
ans=a[i];
}}
return ans;
}}

*/
import java.util.*;
class min
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter size");
int n=sc.nextInt();
int a[]=new int[n];
System.out.println("enter elements:");
for(int i=0;i<n;i++)
{
a[i]=sc.nextInt();
}
System.out.println(min(a));
}
static int min(int a[])
{
int ans=a[0];
for(int i=1;i<a.length;i++)
{
if(a[i]<ans)
{
ans=a[i];
}}
return ans;
}}









