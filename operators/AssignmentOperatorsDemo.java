package operators;

public class AssignmentOperatorsDemo {

    public static void main(String args [])
    {

// assignment operator (=) is used to assign a value to a variable
        int c = 10;

         /*
        =========================================================
        2. COMPOUND ASSIGNMENT OPERATORS
        =========================================================
        combination of  arithmetic + assignment

   we use compound assignment operators when we want to update the value of a variable using its current value

   eg: intead of uing c=c+5; we use c+=5;

        */




        c += 5;  // c = c + 5
        System.out.println(c); // 15

        c -= 3;  // c = c - 3
        System.out.println(c); // 12

        c *= 2;  // c = c * 2
        System.out.println(c); // 24

        c /= 4;  // c = c / 4
        System.out.println(c); // 6

        c %= 5;  // c = c % 5
        System.out.println(c); // 1

    }
}
