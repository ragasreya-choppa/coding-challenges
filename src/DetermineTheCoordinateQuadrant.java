public class DetermineTheCoordinateQuadrant {
    public static void main(String[]args)
    {
        int x = 3;
        int y = 5;
        if(x==0 && y==0)
        {
            System.out.println("origin");
        }
        else if(x==0)
        {
            if(y>0 || y<0)
            {
                System.out.println("y-axis");
            }
        }
        else if(y==0)
        {
            if(x>0 || x<0)
            {
                System.out.println("x-axis");
            }
        }

        else if(x>0 && y<0)
        {
            System.out.println("Q4");
        }
        else if(x<0 && y<0)
        {
            System.out.println("Q3");
        }
        else if (x<0 && y>0)
        {
            System.out.println("Q2");
        }
        else
        {
            System.out.println("Q1");
        }

    }
}
