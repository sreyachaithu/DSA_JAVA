import java.util.*;
class secondLargest{
public static void main(String args[])
{
int a[]={1,8,5,3};
System.out.println(ThirdMax(a));
}
public static int ThirdMax(int nums[])
{
int first=nums[0];
int second=nums[0];
for(int i=0;i<nums.length;i++)
{
if(nums[i]>first)
{
first=second;
second=nums[i];
}
else if(nums[i]>second && nums[i]!=first)
{
second=nums[i];
//first=nums[i];
}
}
return second;
}
}
