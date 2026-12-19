public class RockPaperScissors {
    public static void main(String[]args)
    {
        int x = 1;
        int y = 3;
        /* test case 1 :-
        x = 4/0 , y=4/0
        result = invalid
         */
        if((x>3 || y>3) || (x<=0 || y<=0))
        {
            System.out.println("Invalid Input");
        }
        else if(x==y)
        {
            System.out.println("Draw");
        }
        else if((x<y))
        {
            if(x==1 && y==3)
            {
                System.out.println("Player 1 wins");
            }
            else
            {
                System.out.println("Player 2 wins");
            }

        }
        else if(x>y){
            if(x==3 && y==1)
            {
                System.out.println("Player 2 wins");
            }
            else
            {
                System.out.println("Player 1 wins");
            }

        }

    }
}
