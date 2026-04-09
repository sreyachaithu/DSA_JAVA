import java.util.*;

class uppercase {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String s = sc.nextLine();

        String upper = s.toUpperCase();
        System.out.println("Converted to uppercase: " + upper);
        System.out.println("enter the uppercase string:");
        String lower=s.toLowerCase();
        System.out.println("converted to lower case:"+lower);
    }
}
