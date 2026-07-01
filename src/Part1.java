import java.util.Scanner;

public class Part1 {
    public static void main(String[]args){

//       int age = 21;
//       System.out.println(age);   normal variable declaration

// here we have learned user input via scannner
    double width = 0;
    double height = 0;
    double area = 0;
    boolean isRectangle;

    Scanner scan = new Scanner(System.in);

        System.out.print("Enter the width: ");
        width=scan.nextDouble();
        System.out.print("Enter the Height: ");
        height=scan.nextDouble();
        scan.nextLine();// this is the solution for remove emty string as we call a string variable affter int and double

        System.out.print("Name your Rectangle: "); // this string was places purposly to
        //demonstrate that after an int and double if a string is called there is a problem as the emplty input is taken by string
        String name=scan.nextLine();
        System.out.println("IS Your box and rectangle: ");
        isRectangle=scan.nextBoolean();
        area=width*height;
        System.out.println("The area is: "+area +"cm");
        System.out.println("Your Rectangle name is:  "+name);
        System.out.println("is your box a rectangle? :"+ isRectangle);

        scan.close(); // each scanner must have a close aswell
}}