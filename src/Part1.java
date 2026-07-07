import java.util.Scanner;

public class Part1 {
    public static void main(String[]args){
/*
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
        scan.nextLine();// this is the solution for remove empty string as we call a string variable affter int and double

        System.out.print("Name your Rectangle: "); // this string was places purposely to
        //demonstrate that after an int and double if a string is called there is a problem as the emplty input is taken by string
        String name=scan.nextLine();
        System.out.println("IS Your box and rectangle: ");
        isRectangle=scan.nextBoolean();
        area=width*height;
        System.out.println("The area is: "+area +"cm");
        System.out.println("Your Rectangle name is:  "+name);
        System.out.println("is your box a rectangle? :"+ isRectangle);

        scan.close(); // each scanner must have a close as-well

 */
        //----this will be used for practicing ----------------
/*
    //operators used  !,||,&&
        Boolean isAdmin = true;
        Boolean isloggedIn = true;
        System.out.println("Admin? : " + ( !isAdmin) );//using != not
        System.out.println("Admin has access : "+ (isAdmin || isloggedIn));
    // This is part of math java and narrow casting is used hence the parentheses.
        double randomNum =(Math.random() * 101);
        int randomNum2= (int)(Math.random() *101); // here the number is Cast to be an int
        System.out.println(randomNum);
        System.out.println(randomNum2);
*/
/*
Write a Java program that takes a number from the user and generates an
integer between 1 and 7. It displays the weekday name.
 */
        Scanner scan=new Scanner(System.in);
        int day;
        System.out.println("Enter a number 1-7 to know the day: ");
        day=scan.nextInt();

        switch (day){
            case 1:
                System.out.println("Monday");
            break;
            case 2:
                System.out.println("Tuesday");
            break;
            case 3:
                System.out.println("Wednesday");
            break;
            case 4:
                System.out.println("Thursday");
            break;
            case 5:
                System.out.println("Friday");
            break;
            default:
                System.out.println("Welcome to weekend");

        }








}}