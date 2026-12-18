public class StudentGradeCalculator {
    public static void main(String[]args)
    {
        // additional test case 23 result-F
        int n = 23;
        if(n<0)
        {
            System.out.println("Invalid marks");
        }
        else if (n>=0 && n<=39)
        {
            System.out.println("F");
        }
        else if(n>=40 && n<=59)
        {
            System.out.println("E");
        }
        else if(n>=60 && n<=69)
        {
            System.out.println("D");
        }
        else if(n>=70 && n<=79)
        {
            System.out.println("C");
        }
        else if(n>=80 && n<=89)
        {
            System.out.println("B");
        }
        else if(n>=90 && n<=100)
        {
            System.out.println("A");
        }
        else {
            System.out.println("Invalid marks");
        }
    }
}
