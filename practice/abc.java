import java.util.Scanner;
class abc{
    String AbcCheck(String str)
    {
        char c[]=str.toCharArray();
        for(int i=0;i<c.length;i++)
        {
            if(c[i]=='a' && (i+4)<c.length && c[i+4]=='b')
            {
                return "True";
            }
            else if(c[i]=='b' && (i+4)<c.length && c[i+4]=='a')
            {
                return "True";
            }
        }
        return "False";

    }
    public static void main(String args[])
    {
        String s="lane borrowed";
        abc a=new abc();
        System.out.println(a.AbcCheck(s));
    }
}