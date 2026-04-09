import java.util.*;
class rightrotation
{
public static void main(String args[])
{
int a[]={1,5,6,2,8,9,2,3};
int k=3;
rightRotation(a,k);
System.out.println(Arrays.toString(a));
}
public static void rightRotation(int nums[],int k)
{
int n=nums.length;
k=k%n;
reverse(nums,0,n-k-1);
reverse(nums,n-k,k-1);
reverse(nums,0,n-1);
}

public static void reverse(int nums[],int start,int end)
{
while(start<end)
{
int temp=nums[start];
nums[start]=nums[end];
nums[end]=temp;
start++;
end--;
}
}
}
