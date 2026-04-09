//recursion

/*import java.util.*;
class rec
{
public static void main(String args[])
{
message1();

message2();

message3();

message4();
}



static void message1()
{
System.out.println("chaithu");
}

static void message2()
{
System.out.println("sreya");
}

static void message3()
{
System.out.println("sreshta");
}

static void message4()
{
System.out.println("swetha");
}
}*/
import java.util.*;
class rec
{
    public static void main(String[] args) {
        print1(1);
    }

    static void print1(int n) {
        System.out.println(n);
        print2(2);
    }

    static void print2(int n) {
        System.out.println(n);
        print3(3); // Changed from print2 to print3 to avoid infinite recursion
    }

    static void print3(int n) {
        System.out.println(n);
        print4(4); // Changed from print2 to print4
    }

    static void print4(int n) {
        System.out.println(n);
        print5(5); // Changed from print2 to print5
    }

    static void print5(int n) {
        System.out.println(n);
    }
}



