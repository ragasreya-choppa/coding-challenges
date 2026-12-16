public class MiddleOfThreeNumbers
{
    public static void main(String[]args)
    {
        // initialize values
        int a = 7;
        int b = 7;
        int c = 3;

        // to print a, the value of a should be in between remaining two numbers
        if((a>=b && a<=c) || (a<=b && a>=c))
        {
            System.out.println("Middle Number: " + a);
        }

        // or to print b - the value of b should be in between remaining two numbers
        else if ((b>=a && b<=c) || (b<=a && b>=c))
        {
            System.out.println("Middle Number: "+b);
        }

        // if not, at last print c
        else{
            System.out.println("Middle Number: " + c);
        }
    }
}
