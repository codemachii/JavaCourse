package conditionalstatements;

/*
    ------------------------------------------------------------
    NESTING IF / IF ELSE ANYWHERE
    ------------------------------------------------------------



In Java, any conditional statement can be placed inside another block.

That means inside an if block we can place:

another if

an if else

an else if ladder

or even more nested conditions.

This is called nesting.
    */


public class NestedIfDemo {

    public static void main(String[] args) {

        int score = 49;
        boolean projectSubmitted = false;
        boolean attendanceGood = false;

        if(score >= 50)  // first condition
        {
            if(projectSubmitted)  // second condition
            {
                if(attendanceGood)  // third condition
                {
                    System.out.println("Student passed the course");
                }
                else
                {
                    System.out.println("Improve attendance");
                }
            }
            else
            {
                System.out.println("Submit project to pass");
            }
        }
        else
        {
            System.out.println("Student failed the course");
        }

    }
}