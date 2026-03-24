package conditionalstatements;

/*
============================================================
JAVA CONDITIONAL STATEMENTS DEMONSTRATION PROGRAM
============================================================

In the previous lecture we learned RELATIONAL OPERATORS
such as:

>  <  >=  <=  ==  !=

Relational operators always return a boolean(true or false) result:



We also learned LOGICAL OPERATORS:

&&   (Logical AND)
||   (Logical OR)
!    (Logical NOT)


They are used to combine multiple relational expressions.
Logical operators also always return a boolean(true or false) result.

Example:
(age > 18 && marks > 50)

We can use CONDITIONAL STATEMENTS to make decisions
based on that result.

Java provides the following conditional statements:

1) if statement
2) if else statement
3) else if ladder
4) nested if
*/



public class IfDemo {

    public static void main(String[] args) {

          /*
        ------------------------------------------------------------
        IF STATEMENT
        ------------------------------------------------------------

        The if statement is used to execute a block of code
        only if a condition is true.

        syntax: if(condition)
        {
          //block of code u want to execute

        }
        */

        int age = 19;

        if(age >= 18)
        {
            System.out.println("IF STATEMENT:");
            System.out.println("You are eligible to vote");
        }

        System.out.println("Program Ended");

    }
}