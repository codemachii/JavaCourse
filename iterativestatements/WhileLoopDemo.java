package iterativestatements;

public class WhileLoopDemo {

    public static void main(String args[])
    {
        /*
============================================================
WHILE LOOP
============================================================


    Syntax:

     Initialize variable;

     while(condition check)
     {
     // block of statements

     increment/decrement variable
    }

     Flow:

    First the variable is initialized.

     Then the while loop checks the condition.

    If the condition is true, the code inside the loop executes.

    After executing the code block,
     the variable is incremented or decremented.

     Then the condition is checked again.

    This process keeps repeating
    until the condition becomes false.

    Once the condition becomes false,
    the loop stops.
*/




        int num = 1;   // variable initialization happens first

        while(num <= 5)   // condition is checked
        {
            System.out.println(num);  // loop body executes
            num++;                    // increment happens
        }

        System.out.println("--------------------------------");
    }
}
