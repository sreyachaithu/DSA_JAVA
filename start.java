/*patterns
****
****
****
**** */
/*import java.util.*;
class start
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int n;
System.out.println("enter size");
n=sc.nextInt();


  for(int i=0;i<n;i++)
  {
   for(int j=0;j<n;j++)
   {
    System.out.print("*");
   }
System.out.print("\n");
}
}
}*/




/*
*
**
***
****
*/

/*import java.util.*;
class start
{
public static void main(String args[])
{
for(int i=0;i<4;i++)
{
for(int j=0;j<=i;j++)
{
System.out.print("*");
}
System.out.print("\n");
}}}*/

/*
1
12
123
1234*/


/*import java.util.*;
class start
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int n;
System.out.println("enter size");
n=sc.nextInt();

for(int i=1;i<=n;i++)
{
for(int j=1;j<=i;j++)
{
System.out.print(j);
}
System.out.print("\n");
}}}*/


/*
1234
123
12
1*/
/*import java.util.*;
class start
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int n;
System.out.println("enter size");
n=sc.nextInt();

for(int i=1;i<=n;i++)
{
for(int j=1;j<=i;j++)
{
System.out.print(i);
}
System.out.print("\n");
}}}*/


/*
*****
***
**
*
*/
/*import java.util.*;
class start
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int n;
System.out.println("enter size");
n=sc.nextInt();
for(int i=1;i<=n;i++)
{
for(int j=1;j<=n-i+1;j++)
{
System.out.print("*");
}
System.out.print("\n");
}}}*/

/*
1234
123
12
1
*/

/*import java.util.*;
class start
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int n;
System.out.println("enter size");
n=sc.nextInt();
for(int i=1;i<=n;i++)
{
for(int j=1;j<=n-i+1;j++)
{
System.out.print(j);
}
System.out.print("\n");
}}}*/



/*
1111
222
33
4

*/
/*import java.util.*;
class start
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int n;
System.out.println("enter size");
n=sc.nextInt();
for(int i=1;i<=n;i++)
{
for(int j=1;j<=n-i+1;j++)
{
System.out.print(i);
}
System.out.print("\n");
}}}*/
/*

*
**
***
****
***
**
*

*/
/*import java.util.*;
class start
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int n;
System.out.println("enter size");
n=sc.nextInt();
for(int i=1;i<=2*n-1;i++)
{
int stars=i;
if(i>n) stars=2*n-i;
for(int j=1;j<=stars;j++)
{
System.out.print("*");
}
System.out.print("\n");
}}}
*/


/*
1
01
101
0101
*/




/*import java.util.*;
class start
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("size");
int n=sc.nextInt();
int start=1;
for(int i=0;i<n;i++)
{
if(i%2==0) start=1;
else
start=0;
for(int j=0;j<=i;j++)
{
System.out.print(start);
start=1-start;
}
System.out.print("\n");
}}}
*/

/*
A
AB
ABC
ABCD
*/
/*import java.util.*;
class start
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter character");
int n=sc.nextInt();
for(int i=0;i<n;i++)
{
for(char ch='A';ch<='A'+i;ch++)
{
System.out.print(ch);
}
System.out.print("\n");
}}}*/

/*
ABCD
ABC
AB
A
*/


/*import java.util.*;
class start
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter character");
int n=sc.nextInt();
for(int i=0;i<n;i++)
{
for(char ch='A';ch<='A'+(n-i-1);ch++)
{
System.out.print(ch);
}
System.out.print("\n");
}}}*/
/*
A
AB
ABC
ABCD
*/





/*import java.util.*;
class start {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows:");
        int n = sc.nextInt();
        
        for (int i = 0; i < n; i++) {
            char ch = (char) ('A' + i);
            for (int j = 0; j <= i; j++) {
                System.out.print(ch);
            }
            System.out.println();
        }
        
       // sc.close();
    }
}*/

/*import java.util.*;
class start
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the size");
int n=sc.nextInt();
for(int i=0;i<=n;i++)
{
//space
for(int j=0;j<n-i-1;j++)
{
System.out.print("\n");
}
//character
char ch='A';
int breakpoint =(2*i+1)/2;
for(int j=1;j<=2*i+1;j++)
{
System.out.print(ch);
if(j<=breakpoint)
ch++;
else ch--;

}
System.out.print("\n");
//space
for(int j=0;j<n-i-1;j++){
System.out.print("\n");
}
}}}


*/



/*
import java.util.*;

class Start {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size:");
        int n = sc.nextInt();
        
        for (int i = 0; i < n; i++) {
            // Print spaces before characters
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }
            
            // Print characters
            char ch = 'A';
            for (int j = 0; j <= i; j++) {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
        
        sc.close();
    }
}

*/

/*
1
2 3
4 5 6
7 8 9 10
*/

/*import java.util.*;
class start
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the size");
int n=sc.nextInt();
int num=1;
for(int i=1;i<=n;i++)
{
for(int j=1;j<=i;j++)
{

System.out.print(num);
num=num+1;
}
System.out.print("\n");
}
System.out.print("\t");}}  */
     
      
import java.util.*;
class start
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the size");
int n=sc.nextInt();
int num=1;
for(int i=1;i<=n;i++)
{
for(int j=1;j<=i;j++)
{

System.out.print(num);
num=num*1;
}
System.out.print("\n");
}
System.out.print("\t");}} 
