package inputoutput;

import java.util.Scanner;
public class InputDemo {





        public static void main(String[] args) {

            // System  → class in java.lang package
            //java.lang package along with its classes is imported implicitly
            //so we can access classes of that package directly witout importing
            // in      → static variable inside System class
            // in variable holds object of type InputStream

            // InputStream reads data from the standard input stream
            // Standard input stream is usually connected to the keyboard


            // Scanner is a class used to read input from input stream
            //Scanner is a class in java.util package
            //it is not imported implicitly so we have to import it explicitly

        // Creates a Scanner object and connects it to the  input stream . It does NOT read data yet.
            Scanner sc = new Scanner(System.in);



            // -------------------- nextInt() --------------------
            // Reads an integer value from the input stream

            System.out.print("Enter an integer: ");
            int number = sc.nextInt();

//OverAllflow:
//            User types int data on Keyboard in terminal and press enter
//            --> Standard Input Stream(which is connected to keyboard) sends data to Input Stream
//            --> Scanner reads the input stream  and converts them into specific data types
//            --> Data is stored in the Java variable.;


            // -------------------- nextDouble() --------------------
            // Reads a double value from the input stream

            System.out.print("Enter a decimal number: ");
            double value = sc.nextDouble();

            //OverAllflow:
//            User types double data on Keyboard in terminal and press enter
//            --> Standard Input Stream(which is connected to keyboard) sends data to  Input Stream which
//            --> Scanner reads the input stream  and converts them into specific data types
//            --> Data is stored in the Java variable.;


            // -------------------- next() --------------------
            // Reads a single word (stops at space)

            System.out.print("Enter a word: ");
            String word = sc.next();

            //OverAllflow:
//            User types String data on Keyboard in terminal and press enter
//            --> Standard Input Stream(which is connected to keyboard)  sends data to  Input Stream
//            --> Scanner reads the input stream  and converts them into specific data types
//            --> Data is stored in the Java variable.;


            // Printing the values to confirm input

            System.out.println("Integer entered: " + number);
            System.out.println("Decimal entered: " + value);
            System.out.println("Word entered: " + word);

            //OverAllflow:
//            User types data on Keyboard in terminal and press enter
//            --> Standard Input Stream sends data to Standard Input Stream
//            --> Scanner reads the input stream  and converts them into specific data types
//            --> Data is stored in the Java variable.;


        }
    }

