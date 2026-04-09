//combination problem nCr
import java.util.*;
class combination{
public static int combinationnCr(int n,int r)
{
if(r>n)
return 0;
if(r==0||r==n)
return 1;


int res=1;
for(int i=0;i<r;i++)
{
res=res*(n-i);
res=res/(i+1);
}
return res;
}
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the n and r value:");
int n=sc.nextInt();
int r=sc.nextInt();
System.out.println(combinationnCr(n,r));
}}
