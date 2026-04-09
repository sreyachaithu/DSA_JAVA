import java.util.*;
class thirdLargest{
public static void main(String args[])
{
int a[]={1,2,2,4,6,2,8,9,7}
System.out.println(ThirdMaxElement(a));
}
public static int ThirdMaxElement(int nums[i])
{
int first=nums[0];
int second=nums[0];
int third=nums[0];
for(int i=0;i<nums.length;i++)
{
        if(nums[i]>first)
	{
	first=second;
	second=nums[i];
	}
		else if(nums[i]>second && nums[i]!=first)
		{
		second=third;
		third=nums[i];
		}
	           else if(nums[i]>third && nums[i]!=first && nums[i]!=second)
				{
				third=nums[i];
				}
}			
return third;
}
}
