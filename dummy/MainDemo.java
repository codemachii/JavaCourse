package dummy;

import oops.Calculator;

public class MainDemo extends Calculator{

    public static void main(String[] args) {

        MainDemo calculator = new MainDemo();
        int sum = calculator.sum(10, 5);
        System.out.println(sum);
    }
}