import java.util.Scanner;
public class ReverseANumber
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        int reverse=0;
        System.out.println("Enter a number: ");
        int num = sc.nextInt();

        while(num>0)
        {
            int rem=num%10;
            reverse = reverse * 10 + rem;
            num=num/10;
        }
        System.out.println("Reversed Number: " +reverse);
    }
}