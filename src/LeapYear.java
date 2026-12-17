public class LeapYear {
    public static void main(String[]args)
    {
        /*
        Problem statement
You are given an integer representing a year. Determine whether it is a leap year.

A leap year has 366 days instead of the usual 365 days.
Rules
A year is a leap year if it is divisible by 4.

However, if the year is divisible by 100, it is not a leap year, unless it is also divisible by 400.
Test cases
Input	Expected output
2024	Leap year
2025	Not a leap year
1900	Not a leap year
2000	Leap year
2100	Not a leap year
2400	Leap year
2028	Leap year
2026	Not a leap year
         */

        /* pseudo code
        Get Integer
        first check if it is divisible by 4
        then check if it is divisible by 400
        then check if it is divisible by 100
         */

        // get number
        int n = 2026;
        // first condition - check if number is divisible by 4 -> print-leap year
        // second condition - if number divisible by 100 = not a leap year
        // third condition - if number divisible by 400 = leap year
        if((n%4==0) && ((n%100!=0) || (n%400==0)))
        {
            System.out.println("leap year");
        }
        else{
            System.out.println("not a leap year");
        }
    }

}
