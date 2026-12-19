public class LoanEligibilityChecker {
    public static void main(String[]args)
    {
        int age = 30;
        int salary = 4999;
        int creditScore = 750;

        if((age>=21 && age<=60) && (salary>=2000) && (creditScore>=650))
        {
            if((salary>=5000) && (creditScore>=750))
            {
                System.out.println("Premium Loan");
            }
            else if((salary>=3000) && (creditScore>=700))
            {
                System.out.println("Standard Loan");
            }
            else {
                System.out.println("Basic Loan");
            }

        }
        else{
            System.out.println("Not Eligible");
        }

    }
}
