import java.util.*;
class foreachletter
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the name:");
String name=sc.next();
System.out.println("enter the target:");
char target=sc.next().charAt(0);
System.out.println(search(name,target));
System.out.println(Arrays.toString(name.toCharArray()));
}


static boolean search2(String str,char target)
{
if(str.length()==0)
{
return false;
}
for(char ch:str.toCharArray())
{
if(ch==target)
{
return true;
}
}
return false;
}
static boolean search(String str,char target)
{
if(str.length()==0)
{
return false;
}
for(int i=0;i<str.length();i++)
{
if(target==str.charAt(i))
{
return true;
}
}
return false;
}}
