package conditionalstatements;

public class IfElseDemo {

    public static void main(String[] args) {
          /*
        ------------------------------------------------------------
        IF ELSE STATEMENT
        ------------------------------------------------------------


        Sometimes we need to run one block when condition is true
        and another when it is false.
        */

        int temperature = 29;

        if(temperature > 30)
        {

            System.out.println("It is a hot day");
        }
        else
        {
            System.out.println("It is not very hot");
        }

        System.out.println("Program Ended");

    }
}