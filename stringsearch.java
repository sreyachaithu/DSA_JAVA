/*import java.util.*;
class stringsearch
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
String name="chaithanya";
char target='h';
System.out.println(search(name,target));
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
}}*/


import java.util.*;
class stringsearch
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the name:");
String name=sc.next();
System.out.println("enter the character:");
char target=sc.next().charAt(0);
System.out.println(search(name,target));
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
