package conditionalstatements;

public class ElseIfDemo {

    public static void main(String[] args) {

        /*
        ------------------------------------------------------------
        ELSE IF LADDER
        ------------------------------------------------------------


      We use the else if ladder to check multiple conditions from top to bottom and
      execute the block of code of the condition that becomes true first.

        */

        int marks = 75;

        System.out.println("ELSE-IF LADDER:");

        if(marks >= 90)
        {
            System.out.println("Grade A");
        }
        else if(marks >= 70)
        {
            System.out.println("Grade B");
        }
        else if(marks >= 50)
        {
            System.out.println("Grade C");
        }
        else
        {
            System.out.println("Fail");
        }

        System.out.println("Program Ended");

    }
}