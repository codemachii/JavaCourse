

import java.util.Scanner;

/*
============================================================
CODING CHALLENGE – CONDITIONAL STATEMENTS PRACTICE
============================================================

In this challenge you must practice:

✔ if statement
✔ if - else statement
✔ else - if ladder
✔ nested if
✔ logical operators

Read the TODO instructions and complete the program.
*/

public class CodingChallenge {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        /*
        ------------------------------------------------------------
        CHALLENGE 1 : IF STATEMENT
        ------------------------------------------------------------

        Ask the user to enter the amount in their bank account.

        If the balance is greater than or equal to 1000,
        print:

        "You can withdraw cash from the ATM"
        */

        System.out.print("Enter your bank balance: ");
        int balance = scanner.nextInt();

        // TODO: Write an IF statement



        /*
        ------------------------------------------------------------
        CHALLENGE 2 : IF - ELSE
        ------------------------------------------------------------

        Ask the user to enter the speed of a car.

        If speed is greater than 80,
        print "Overspeeding!"

        Otherwise print "Driving safely"
        */

        System.out.print("Enter car speed: ");
        int speed = scanner.nextInt();

        // TODO: Write an IF-ELSE statement



        /*
        ------------------------------------------------------------
        CHALLENGE 3 : ELSE-IF LADDER
        ------------------------------------------------------------

        Ask the user to enter a number between 1 and 7.

        Print the day of the week.

        1 -> Monday
        2 -> Tuesday
        3 -> Wednesday
        4 -> Thursday
        5 -> Friday
        6 -> Saturday
        7 -> Sunday

        Otherwise print "Invalid day".
        */

        System.out.print("Enter a number (1-7): ");
        int day = scanner.nextInt();

        // TODO: Write an ELSE-IF ladder



        /*
        ------------------------------------------------------------
        CHALLENGE 4 : NESTED IF
        ------------------------------------------------------------

        A person can enter a movie theatre only if:

        they have a ticket
        AND
        their age is 13 or above.

        Ask the user:

        age
        do they have a ticket (true/false)

        Use nested IF statements to print:

        "You can watch the movie"


        else

        u cannot watch the movie
        */

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("Do you have a ticket (true/false): ");
        boolean hasTicket = scanner.nextBoolean();

        // TODO: Write a NESTED IF statement



        /*
        ------------------------------------------------------------
        CHALLENGE 5 : LOGICAL OPERATORS
        ------------------------------------------------------------

        A user can unlock a phone only if:

        passwordCorrect is true
        AND
        fingerprintVerified is true

        Ask the user for both values (true/false).

        If both are true print:

        "Phone unlocked"

        Otherwise print:

        "Access denied"
        */

        System.out.print("Is password correct (true/false): ");
        boolean passwordCorrect = scanner.nextBoolean();

        System.out.print("Is fingerprint verified (true/false): ");
        boolean fingerprintVerified = scanner.nextBoolean();

        // TODO: Use logical AND operator



        /*
        ------------------------------------------------------------
        BONUS CHALLENGE
        ------------------------------------------------------------

        Ask the user to enter a number.

        Check whether the number is:

        EVEN
        or
        ODD

        using the modulo operator (%).
        */

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // TODO: Write logic to check even or odd



        scanner.close();
    }
}