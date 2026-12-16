public class CheckWhetherThreeSidesCanFormATriangle {
    public static void main(String[]args)
    {
        /* problem statement- Check whether three sides can form a triangle
//        Input (a, b, c)	Expected output
//        3, 4, 5	Valid triangle
//        5, 5, 5	Valid triangle
//        1, 2, 5	Invalid triangle
//        1, 2, 3	Invalid triangle
//        0, 4, 5	Invalid triangle
//        -3, 4, 5	Invalid triangle
//        7, 3, 5	Valid triangle*/
        /* by observing the problem statement and given test cases-
        i understand - the sum of any two sides should be greater than the Third Side
         */
        // lets take three variables for storing values
        int a =1;
        int b =5;
        int c =2;
        // possible scenarios for Valid Traingle - { (a+b)>c , (a+c)>b , (b+c)>a } - print ( "Valid Traingle" )
        // else ->  print ( "Invalid Triangle" )
        if ((a+b)>c && (a+c)>b && (b+c)>a)
        {
            System.out.println("Valid Triangle");
        }
        else
        {
            System.out.println("Invalid Triangle");
        }

    }
}
