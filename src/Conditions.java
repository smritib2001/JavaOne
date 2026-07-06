import java.util.Scanner;
public class Conditions {

    public static void main(String[] args){
    // if statement= executes code id the condition evalutes to be true

        int age =75;

        if(age>=75){
      //      System.out.println("Youre old");
        } else if (age>=18) {

            System.out.println("you are an adult");

        } else {
            System.out.println("You're not an adult");
        }
        Scanner scan=new Scanner(System.in);

       /*
       1. Check Positive or Negative Number
          Write a Java program to get a number from the user and print whether it is positive or negative.


        System.out.print("Please enter a number: ");
        int num=scan.nextInt();
        if (num>=0){
            System.out.println("This is a Positive Number ");
        }else {
            System.out.println("Error: A negative number");
        } */

    /*
    Find Greatest Among Three Numbers
    Write a Java program that takes three numbers from the user and prints the greatest number.
     */
    /*
        int num1;  int num2; int num3;
        System.out.print("Enter Number 1:");
        num1=scan.nextInt();
        System.out.print("Enter Number 2:");
        num2=scan.nextInt();
        System.out.print("Enter Number 3:");
        num3=scan.nextInt();

        if (num1>num2 & num1>num3){
            System.out.println(num1);
        } else if (num2>num3 ) {
            System.out.println(num2);
        }else{
            System.out.println(num3);
        }
    */

// data casting = changing one data type to another this is narrowing cation bigger to smaller.
        double ageExactly=25.6;
        int ageYears= (int) ageExactly ; // here the new variable is formed and then int parenthesis () tells the
        //double variable to change into int. so it value is changed into a whole number.

        System.out.println(ageExactly);
        System.out.println(ageYears);

    }
}
