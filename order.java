/*import java.util.*;
class order
{
public static void main(String args[])
{
int num[]={23,45,1,2,8,19,-3,16,-11,28};
int target=19;
int ans=linear_search(num,target);
System.out.println(ans+"");
}
//search in the array:return index if item found
//otherwise if the item not found 
static int linear_search(int a[],int target)
{
if(a.length==0){
return -1;
}

//run afor loop
for(int i=0;i<a.length;i++)
{
//check if every element equal to target
int element=a[i];
if(element==target)
{
return i;
}}
return -1;
}}

*/

import java.util.*;
class order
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
int ans=linear_search(a,target);
System.out.println(ans+"");
}
//search in the array:return index if item found
//otherwise if the item not found 
static int linear_search(int a[],int target)
{
if(a.length==0){
return -1;
}

//run afor loop
for(int i=0;i<a.length;i++)
{
//check if every element equal to target
int element=a[i];
if(element==target)
{
return i;
}}
return -1;
}}



