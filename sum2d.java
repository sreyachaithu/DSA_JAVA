import java.util.*;
class sum2d
{
public static void main(String args[])
{
public int maximum(int a[][])
int ans=Integer.MIN_VALUE;
for(int i=0;i<a.length;i++)
{
int sum=0;
for(int j=0;j<a[i].length;j++)
{
sum=sum+a[i][j];
}
if(sum>ans)
{
ans=sum;
}
}
return ans;
}}
