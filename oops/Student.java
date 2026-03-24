package oops;

public class Student {

    String name;
    int m1,m2,m3;

   public int calculateTotal()
    {
        //this = student1
        return this.m1+this.m2+this.m3;
    }

   public double calculateAverage()
    {
        //this = student1
        int total = this.calculateTotal();//this.calculateTotal = student1.calcualteTotal

        return total/3.0;
    }

    public boolean isPassed() {

//this = student1

        double average = this.calculateAverage();//this.calculateAverage = student1.cac....

        if (average >= 50) {
            return true;
        } else {
            return false;
        }
    }

   public static void main(String args[])
   {
       Student student1 = new Student();

       //asssign value

       student1.name ="robin";

       student1.m1=90;
       student1.m2=90;
       student1.m3=90;

      int total= student1.calculateTotal();
      double avg = student1.calculateAverage();
      boolean pass = student1.isPassed();


      System.out.println(total);
       System.out.println(avg);
       System.out.println(pass);


    }
}
