package iterativestatements;

public class DoWhileLoopDemo {
    public static void main(String[] args) {
 /*
============================================================
DO WHILE LOOP
============================================================

    Syntax:

     Initialize variable;

    do
    {
     // block of code

     increment/decrement variable
    }
    while(condition check);

     Flow:

    First the variable is initialized.

    Then the code inside the do block runs once
    without checking the condition.

    After executing the code block,
    the variable is incremented or decremented.

    Then the condition is checked.

    If the condition is true,
    the loop runs again.

    If the condition becomes false,
    the loop stops.

     Note:
    In a do while loop, the code block
    always executes at least one time.
*/


        System.out.println("DO WHILE LOOP OUTPUT");

        int value = 1;   // variable initialization

        do
        {
            System.out.println(value);  // runs first time without condition check
            value++;                    // increment
        }
        while(value <= 5);              // condition check happens here

        System.out.println("--------------------------------");
    }
}
