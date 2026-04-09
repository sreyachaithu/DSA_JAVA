import java.util.*;
class ascii
{
     void Ascii(String s)
    {
        for(int i=0;i<s.length();i++)
        {
        char c=s.charAt(i);
        
          System.out.println(c + " " + (int)c);
        }
    }
    public static void main(String args[])
    {
    ascii a=new ascii();
   a.Ascii("its simple");
    }
}