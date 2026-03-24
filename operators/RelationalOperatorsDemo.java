package operators;/*
============================================================
COMPARISON (RELATIONAL) OPERATORS IN JAVA
============================================================

Relational operators are used to compare two values.

The result of a relational operation is always:
true  or  false (boolean)

These operators are commonly used in:
• if statements
• loops


------------------------------------------------------------
RELATIONAL OPERATORS
------------------------------------------------------------

==   Equal to
!=   Not equal to
>    Greater than
<    Less than
>=   Greater than or equal to
<=   Less than or equal to
*/

public class RelationalOperatorsDemo {

    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        /*
        ------------------------------------------------------------
        EQUAL TO (==)
        Checks if two values are equal
        ------------------------------------------------------------
        */

        boolean equalResult = (a == b);

        System.out.println("a == b : " + equalResult);//false


        /*
        ------------------------------------------------------------
        NOT EQUAL TO (!=)
        Checks if two values are NOT equal
        ------------------------------------------------------------
        */

        boolean notEqualResult = (a != b);

        System.out.println("a != b : " + notEqualResult);//true


        /*
        ------------------------------------------------------------
        GREATER THAN (>)
        Checks if left value is greater than right value
        ------------------------------------------------------------
        */

        boolean greaterResult = (a > b);

        System.out.println("a > b : " + greaterResult);//true


        /*
        ------------------------------------------------------------
        LESS THAN (<)
        Checks if left value is smaller than right value
        ------------------------------------------------------------
        */

        boolean lessResult = (a < b);

        System.out.println("a < b : " + lessResult);//false


        /*
        ------------------------------------------------------------
        GREATER THAN OR EQUAL TO (>=)
        ------------------------------------------------------------
        */

        boolean greaterEqualResult = (a >= b);

        System.out.println("a >= b : " + greaterEqualResult);//true


        /*
        ------------------------------------------------------------
        LESS THAN OR EQUAL TO (<=)
        ------------------------------------------------------------
        */

        boolean lessEqualResult = (a <= b);

        System.out.println("a <= b : " + lessEqualResult);//false



    }
}