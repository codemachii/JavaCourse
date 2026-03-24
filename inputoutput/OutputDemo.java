package inputoutput;

public class OutputDemo {


        public static void main(String[] args) {
             //System.out.println(...);
            // System  → class in java.lang package
            //java.lang package along with its classes is automatically imported(import java.lang.*;)
            //so we can access classes of that package directly witout importing explicitly
            // out     → static variable inside System class
            // out variable holds object of type PrintStream

            // PrintStream writes data to the standard output stream
            // The standard output stream is usually connected to the terminal/console
           // so next Terminal displays data

            //OverAllFlow:
            // System.out.println(data) --> Printstrean writes to Standard Output Stream
            // --> Standard Output Stream sends data to the connected Terminal
            // --> Terminal displays data and moves cursor to the next line.


            // -------------------- print() --------------------
            // print() prints the data but DOES NOT move the cursor to the next line

            System.out.print("Hello ");
            System.out.print("Java ");
            // Output so far: Hello Java (cursor stays on same line)


            float value = 3.225f;


            // -------------------- printf() --------------------
            // printf() is used for formatted printing
            // "%.2f" means print a floating point number with 2 digits after the decimal

            System.out.printf("%.2f", value);
            // Output now: Hello Java 3.23


            // -------------------- println() --------------------
            // println() prints the data AND moves the cursor to the next line

            System.out.println();
            System.out.println("This line appears on the next line");

        }
    }

