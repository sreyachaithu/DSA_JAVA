import java.util.*;
class range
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
System.out.println("enter the target:");
int target=sc.nextInt();
System.out.println("enter the range for starting index:");
int c=sc.nextInt();
System.out.println("enter the range for end index:");
int b=sc.nextInt();
System.out.println(linear_search(a,target,c,b));
}
static int linear_search(int a[],int target,int start,int end)
{
if(a.length==0){
return -1;
}

//run a for loop
for(int i=start;i<=end;i++)
{
//check if every element equal to target
int element=a[i];
if(element==target)
{
return i;
}}
return -1;
}}




/*import java.util.*;

class Range {
    public static void main(String[] args) {
        int a[] = {18, 12, -7, 3, 14, 28};
        int target = 3;
        // Correct method call with appropriate parameters
        System.out.println(linear_search(a, target, 1, 4));
    }

    static int linear_search(int[] a, int target, int start, int end) {
        // Validate start and end indices
        if (a.length == 0 || start < 0 || end >= a.length || start > end) {
            return -1;
        }

        // Run a for loop to search within the specified range
        for (int i = start; i <= end; i++) {
            if (a[i] == target) {
                return i;
            }
        }
        return -1;
    }
}*/

