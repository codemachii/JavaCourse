package basics;

//variables lecture
public class Demo {

    public static void main(String args[])
    {

   //byte size = 1 byte (8bits) 1 bit is sign ,7 bits is used to store
   // range =-2^7 to 2^7-1
        byte age=127;

    //short size = 2bytes (16 bits) 1 bit is a sign bit,15 bits is used to store values
     // range 2^ 15 to 2^ 15 -1
        short year=2026;

     // int size =4 bytes 32 bits, 1 bit is a sign bit,31 bits is used to store values
//         range - 2^ 31 to 2^31 -1
        int population=10000000;

        //long size = 8 bytes .64 bis , 1 bit is a sign,63 bits is used to store values
        //range = 2^63 to 2^ 63-1
        long distance = 1500000000;

//        float
// size 4 bytes 32 bits
        // precision upto  7 digits
        float price =99.555555555555555555555555f;

        System.out.println(price);

        //double size= 4 bytes (32 bits)
        //precision upto 16 digits
        double price2=99.555555555555555555555555555555555555555555;
        System.out.println(price2);

        //char
        //use to store single character
        //size 2 bytes
        // so range 0 to 2^16-1
        // java use unicode to store characters
        //unicode assigns a unique number to every character

        char grade = 'A';

        System.out.println((int) grade);

        char grade2='a';

        System.out.println((int) grade2);


        //boolean
        //1 bit
        //range true or false
        boolean isPass=true;








    }
}
