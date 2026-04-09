/*
 * Have the function AlphabetSoup(str) take the str string parameter being passed and return the string with
 * the letters in alphabetical order (ie. hello becomes ehllo).
 * Assume numbers and punctuation symbols will not be included in the string.
 */
import java.util.Arrays;
import java.util.Scanner;
class ArraysSort{
    String sortNum(String str)
    {
        char c[]=str.toCharArray();
        Arrays.sort(c);
        return new String(c);
    }
    public static void main(String args[])
    {

      ArraysSort a=new ArraysSort();
      System.out.println(a.sortNum("hello"));

    }
}