package conditionalstatements;

/*
============================================================
SWITCH EXPRESSION IN JAVA
============================================================

In modern Java (Java 14+), switch can also be used
as an expression.

Instead of executing only code blocks like the
traditional switch statement, a switch expression
can also return a value.

In switch expressions we use:

->  (arrow operator)

instead of break statements.
*/

public class SwitchExpression {

    public static void main(String[] args) {

        /*
        ============================================================
        BASIC SWITCH EXPRESSION
        ============================================================

        If the expression value is equal to a case value, the corresponding result is returned.
        */

        int number = 10;

        String result = switch(number)
        {
            case 1 -> "One";
            case 2 -> "Two";
            case 3 -> "Three";
            default -> "Unknown";
        };

        System.out.println("Switch Expression Result: " + result);

        System.out.println("--------------------------------");

          /*
============================================================
RULES FOR SWITCH EXPRESSIONS
============================================================

1) Each case must return a value.

2) The type of the returned value must match the
   variable receiving the result.

3) The arrow operator (->) is used instead of break.

4) If a case block contains multiple statements,
   curly braces {} must be used and 'yield' keyword must be used to return the value.

5) The default is not optional,we must return a value
*/


       /*
------------------------------------------------------------
SWITCH EXPRESSION WITH MULTIPLE STATEMENTS
------------------------------------------------------------

When we need to execute multiple statements
inside a case block, we use curly braces {}.

The 'yield' keyword is used to return the
corresponding result.
*/

        int num = 1;

        String output = switch(num)
        {
            case 1 ->
            {
                System.out.println("Processing case 1");
                yield "Value is One";
            }

            case 2 ->
            {
                System.out.println("Processing case 2");
                yield "Value is Two";
            }

            default -> "Other Value";
        };

        System.out.println(output);

        System.out.println("--------------------------------");




    }



}