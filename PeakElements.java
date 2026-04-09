import java.util.*;
class Solution {
public static void main(String args[])
{
int a[]={3,2,1,5,2};
System.out.println(findPeakElement(a));
}
    public static int findPeakElement(int[] nums) {
        int largest=nums[0];
       int ind=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]>largest)
            {
                largest=nums[i];
                ind=i;
            }
        }
            return ind;
        }
    }
