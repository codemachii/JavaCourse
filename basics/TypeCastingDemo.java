package basics;

public class TypeCastingDemo {

    public static void main(String args[])
    {
        //implicit type casting

        int myIntNum = 16;
        double myDoubleNum = myIntNum;

        System.out.println(myIntNum);
        System.out.println(myDoubleNum);


        // explicit type casting

        double numDouble = 3.14;

        int numInt = (int) numDouble;

        System.out.println(numDouble);
        System.out.println(numInt);

     //OverFlow
        //-2147483648 TO 2147483647

        int max = 2147483647;
        int overflowNum=max + 1;

        System.out.println(overflowNum);

        //underflow
        int min = -2147483648;

        int underflowNum = min - 1;


        System.out.println(underflowNum);




    }
}
