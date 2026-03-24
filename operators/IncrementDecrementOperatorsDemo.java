package operators;/*
============================================================
INCREMENT AND DECREMENT OPERATORS IN JAVA
============================================================

++  → Increment operator (adds 1 to the value of the variable)
--  → Decrement operator (subtracts 1 from the value of the variable)

There are two types:

1) Pre Increment / Pre Decrement
Operation happens FIRST, then value is used.

2) Post Increment / Post Decrement
Value is used FIRST, then operation happens.

------------------------------------------------------------
*/





public class IncrementDecrementOperatorsDemo {

        public static void main(String[] args) {

        /*
        ------------------------------------------------------------
        1) PRE INCREMENT
        ------------------------------------------------------------
        Value is increased FIRST, then assigned.
        */

            int a = 10;

            int result1 = ++a;   // a becomes 11 first, then assigned

            System.out.println("PRE INCREMENT");
            System.out.println("Result value : " + result1);//11
            System.out.println("a value      : " + a);//11

            System.out.println("--------------------------------");


        /*
        ------------------------------------------------------------
        2) POST INCREMENT
        ------------------------------------------------------------
        Value is assigned FIRST, then increment happens.
        */

            int b = 10;

            int result2 = b++;   // value 10 assigned first, then b becomes 11

            System.out.println("POST INCREMENT");
            System.out.println("Result value : " + result2);//10
            System.out.println("b value      : " + b);//11

            System.out.println("--------------------------------");


        /*
        ------------------------------------------------------------
        3) PRE DECREMENT
        ------------------------------------------------------------
        Value is decreased FIRST, then assigned.
        */

            int c = 10;

            int result3 = --c;   // c becomes 9 first, then assigned

            System.out.println("PRE DECREMENT");
            System.out.println("Result value : " + result3);//9
            System.out.println("c value      : " + c);//9

            System.out.println("--------------------------------");


        /*
        ------------------------------------------------------------
        4) POST DECREMENT
        ------------------------------------------------------------
        Value is assigned FIRST, then decrement happens.
        */

            int d = 10;

            int result4 = d--;   // value 10 assigned first, then d becomes 9

            System.out.println("POST DECREMENT");
            System.out.println("Result value : " + result4);//10
            System.out.println("d value      : " + d);//9

            System.out.println("--------------------------------");




        }
    }

