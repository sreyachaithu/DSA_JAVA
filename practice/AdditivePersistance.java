import java.util.*;
class AdditivePersistance{
    int AdditivePersistances(int num)
    {
        int count=0;
        while(num>=10)  // Repeat until the number becomes a single digit
        {
            int sum=0;
            while(num>0)
            {
                sum=sum+num%10; // take last digit and add
                num /= 10;   // remove last digit
            }
            num=sum; // new number is the sum of digits
            count++;//one step completed 2+7+1+8=18
            //next step 1+8=9 if the single digit comes stop count=2
        }
        return count;
    }
    public static void main(String args[])
    {
AdditivePersistance a=new AdditivePersistance();

System.out.println(a.AdditivePersistances(2718));
        
    }
}