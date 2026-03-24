package conditionalstatements;/*
============================================================
SWITCH STATEMENT IN JAVA
============================================================
In Java, when we need to compare the value of a variable with multiple possible values
and take a decision based on that, we can use the switch statement

The switch statement compares the expression value inside switch() with the case values from top to bottom.

When case value is equal to expression value, that case code will get executed.

Usually we use a break statement at the end of each ,  break stops execution of the switch block.

If the break statement is not used, execution continues to the next case statements even if their case values do not match.

------------------------------------------------------------
 SYNTAX
------------------------------------------------------------


switch(expression)
{
    case value1:
        // code
        break;

    case value2:
        // code
        break;

    ...

    default:
        // default code
}


*/


public class SwitchStmt {


    public static void main(String args[])
    {
       /*
        ------------------------------------------------------------
        BASIC SWITCH STATEMENT
        ------------------------------------------------------------
        */
        /*
        ------------------------------------------------------------
                IMPORTANT RULES
        ------------------------------------------------------------

        1) Case values must be unique.

        2) Switch expression type and case type must match.

            Switch supports: byte ,short,int ,char,String,enum,wrapper types like Byte ,Short,Integer,Character
            */

        int day = 4;

        switch(day)
        {
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            default:
                System.out.println("Invalid Day");
        }

        System.out.println("--------------------------------");



/*
        ------------------------------------------------------------
                IMPORTANCE OF BREAK
        ------------------------------------------------------------

        break stops execution of the switch block.

            Without break, execution continues
        to the next cases.
        */

        int value = 1;

        switch(value)
        {
            case 1:
                System.out.println("Case 1 executed");
               break;
            case 2:
                System.out.println("Case 2 executed");
           break;
            case 3:
                System.out.println("Case 3 executed");
                break;
            default:
                System.out.println("Invalida case");
        }

        System.out.println("--------------------------------");





/*
============================================================
COMBINING MULTIPLE CASE VALUES IN SWITCH
============================================================

Sometimes multiple case values need to execute
the same block of code.

In such situations, we can combine cases.

If any of the case values match the switch expression,
that block will get executed.
*/


        String day1 = "Monday";

        switch(day1)
        {
            case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday":
                System.out.println("Weekday");
                break;

            case "Saturday", "Sunday":
                System.out.println("Weekend");
                break;

            default:
                System.out.println("Invalid day");
        }
    }
}
