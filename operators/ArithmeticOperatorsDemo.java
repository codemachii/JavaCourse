package operators;

/*
OPERATOR:
   A symbol used to  perform a specific operation.(eg:+.*,etc..)

OPERAND:
  The values or variables on which the operation is performed.
 Example:
        int x = 6;
        System.out.println(x + 2);

        Here:
        x and 2 are operands
        + is the operator
Expression:
A combination of operands and operators that produces a value.
 eg: int result = (5 + 2) * 3;
 Here: (5 + 2) → expression

Operators are used to perform operations on:
      • Variables
      • Values
      • Expressions



 JAVA TYPES OF OPERATORS
    ----------------------------

    1. Arithmetic Operators
    2. Assignment Operators
    3. Comparison (Relational) Operators
    4. Logical Operators
    5. Bitwise Operators


*/
public class ArithmeticOperatorsDemo {


    public static void main(String args[])
    {


        /*
        ==========================================================
        1. ARITHMETIC OPERATORS
        ==========================================================

        Used to perform common mathematical operations.

        Operators:
        +  Addition
        -  Subtraction
        *  Multiplication
        /  Division (gives the quotient as the result)
        %  Modulo (gives remainder as the result)


        */
        int a = 10;
        int b = 5;



        System.out.println("----- Arithmetic Operators -----");

        int addition = a + b;
        int subtraction = a - b;
        int multiplication = a * b;
        int division = a / b;
        int remainder = a % b; //returns

        System.out.println("a + b = " + addition);
        System.out.println("a - b = " + subtraction);
        System.out.println("a * b = " + multiplication);
        System.out.println("a / b = " + division);
        System.out.println("a % b = " + remainder);      // remainder







    }
}
