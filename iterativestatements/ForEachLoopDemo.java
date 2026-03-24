package iterativestatements;

public class ForEachLoopDemo {
    /*
============================================================
FOR EACH LOOP
============================================================

The for each loop is mainly used to iterate
through arrays or collections.

Syntax:

for(datatype variable : array/collection)
{
    // block of statements
}
it means for each element in the array or collection,
store it in the variable and execute the loop body

Flow:

First the array is created.

The for each loop automatically takes
one element from the array at a time.

That element is stored in the loop variable.

Then the code inside the loop executes
using that value.

After that, the next element from the array
is taken automatically.

This process continues until
all elements in the array are processed.


*/

    public static void main(String[] args) {

        int numbers[] = {10, 20, 30, 40, 50};

        for(int n : numbers)
        {
            System.out.println(n);
        }

        System.out.println("--------------------------------");



    }
}
