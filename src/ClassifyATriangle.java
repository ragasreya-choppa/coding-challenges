public class ClassifyATriangle {
    public static void main(String[]args)
    {
        /*
        Problem statement
Given three integers representing the sides of a triangle,
determine whether it is an equilateral, isosceles, scalene, or invalid triangle.
         */

        int a = 0;
        int b = 0;
        int c = 0;

        if((a+b)<=c || (b+c)<=a || (a+c)<=b)
        {
            System.out.println("Invalid Triangle");
        }
        else if((a==b) && (b==c) && (c==a))
        {
            System.out.println("Equilateral Triangle");
        }
        else if((a==b) || (b==c) || (c==a))
        {
            System.out.println("Isosceles Triangle");
        }
        else if((a!=b) && (b!=c) && (c!=a))
        {
            System.out.println("Scalene Triangle");
        }



    }
}
