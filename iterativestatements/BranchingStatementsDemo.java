package iterativestatements;
/*
============================================================
BRANCHING STATEMENTS
============================================================

Branching statements change the normal flow of loops.

Two commonly used branching statements are:
        1. break
        2. continue
        */

public class BranchingStatementsDemo {

    public static void main(String[] args) {



/*
============================================================
BREAK STATEMENT
============================================================

The break statement is used to stop
the execution of a loop(for,while,do while,for each).



/*
------------------------------------------------------------
BREAK WITH A SINGLE FOR LOOP
------------------------------------------------------------

Once break is executed, the loop stops
and control moves to the statement
after the loop.

*/

        System.out.println("BREAK WITH SINGLE LOOP");

        for(int i = 1; i <= 5; i++)
        {
            if(i == 3)
            {
                break;   // loop stops when i becomes 3
            }

            System.out.println(i);
        }

        System.out.println("--------------------------------");


/*
------------------------------------------------------------
BREAK WITH NESTED FOR LOOPS
------------------------------------------------------------


If break is used inside the inner loop,
only the inner loop stops.

The outer loop continues its next iteration.
*/

        System.out.println("BREAK WITH NESTED LOOPS");

        for(int outer = 1; outer <= 3; outer++)
        {
            for(int inner = 1; inner <= 5; inner++)
            {
                if(inner == 3)
                {
                    break;   // terminates only the inner loop
                }

                System.out.println("outer = " + outer + ", inner = " + inner);
            }
        }

        System.out.println("--------------------------------");












         /*
        ============================================================
        CONTINUE STATEMENT
        ============================================================

        The continue statement skips the current iteration
        and moves the loop to the next iteration.
        */

        System.out.println("CONTINUE STATEMENT OUTPUT");

        for(int i = 1; i <= 6; i++)
        {
            if(i == 3)
            {
                continue;
            }

            System.out.println(i);
        }

        System.out.println("--------------------------------");



    }

}
