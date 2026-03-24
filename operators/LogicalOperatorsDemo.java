package operators;/*
============================================================
LOGICAL OPERATORS IN JAVA
============================================================

// Logical operators combine multiple relational conditions.


Logical operators always return:
true or false

------------------------------------------------------------
TYPES OF LOGICAL OPERATORS
------------------------------------------------------------

&&  → Logical AND
||  → Logical OR
!   → Logical NOT

------------------------------------------------------------
*/

public class LogicalOperatorsDemo {

    public static void main(String[] args) {

        int age = 20;
        int marks = 75;

        /*
        ------------------------------------------------------------
        LOGICAL AND (&&)

        Condition becomes TRUE only if ALL conditions are true
        ------------------------------------------------------------
        */

        boolean andResult = (age > 18 && marks > 50);

        System.out.println("age > 18 && marks > 50 : " + andResult);//true



        /*
        ------------------------------------------------------------
        LOGICAL OR (||)

        Condition becomes TRUE if AT LEAST ONE condition is true
        ------------------------------------------------------------
        */

        boolean orResult = (age < 18 || marks > 50);

        System.out.println("age < 18 || marks > 50 : " + orResult);//true



        /*
        ------------------------------------------------------------
        LOGICAL NOT (!)

        It reverses the result.
        true becomes false
        false becomes true
        ------------------------------------------------------------
        */

        boolean condition = (age > 18);//true

        boolean notResult = !condition;//false

        System.out.println("age > 18 : " + condition);
        System.out.println("!(age > 18) : " + notResult);




    }
}