package iterativestatements;
/*
============================================================
ITERATIVE STATEMENTS (LOOPS) IN JAVA
============================================================


sometimes we need to execute the
same block of code multiple times.

Instead of writing the same code again and again,
Java provides ITERATIVE STATEMENTS (LOOPS).

Loops allow a block of code to run repeatedly
based on a condition.
*/
public class ForLoopDemo {

    public static void main(String args[])
    { /*
        ============================================================
        FOR LOOP
        ============================================================

        The for loop is commonly used when we know
        how many times the loop should execute.

        Syntax:

        for(initialization of variable; condition check; increment/decrement of variable)
        {
            // code block
        }


        First the variable is initialized.

        Then the condition is checked.

       If the condition is true, the code inside the loop executes.
       After executing the code, the increment/decrement statement runs.

       Then again the condition is checked.

       This process keeps repeating until the condition becomes false.
       Once the condition becomes false, the loop stops.

        */

        for(int i = 1; i <= 5; i++)
        {
            System.out.println(i);
        }

        System.out.println("--------------------------------");


                                          /*
------------------------------------------------------------

    NESTED FOR LOOP

    We can nest one for loop inside another for loop.
    This is called a nested for loop.

    For every single iteration of the outer for loop,
    the inner for loop runs completely from start to end.

    So the inner loop finishes all its iterations
    before the outer loop moves to its next iteration.

------------------------------------------------------------

*/

        for(int row = 1; row <= 3; row++)
        {
            for(int col = 1; col <= 3; col++)
            {
                System.out.println("row = " + row + ", col = " + col);
            }
        }

        System.out.println("--------------------------------");



    }
}
