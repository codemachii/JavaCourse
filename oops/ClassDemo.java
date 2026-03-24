package oops;
class Car
{
    String name;
    String color;
    int maxSpeed;

}


public class ClassDemo {

    public static void main(String args[])
    {
     //ClassName objectnam = new ClassName();

       Car car1 = new Car();

       car1.name = "bmw";
       car1.color = "red";
       car1.maxSpeed = 120;

       Car car2 = new Car();

       car2.name ="audi";
       car2.color="black";
       car2.maxSpeed = 140;

       System.out.println(car1.name);
        System.out.println(car1.color);
        System.out.println(car1.maxSpeed);


        System.out.println(car2.name);
        System.out.println(car2.color);
        System.out.println(car2.maxSpeed);








    }
}
