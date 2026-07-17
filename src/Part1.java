import java.util.Scanner;

public class Part1 {
    public static void main(String[]args){
        Scanner scan=new Scanner(System.in);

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
 */
/*//Write a program that will take in a start number and an end number from a user.
 //Then, using a while loop show all the values from the start to the end number


        System.out.print("Please enter Start Number: ");
        int  startNumber = scan.nextInt();
        System.out.print("Please Enter End Number: ");
        int endNumber = scan.nextInt();

        while(startNumber<=endNumber){
            System.out.print(startNumber +" ");
            startNumber++;
        }
        System.out.println("Number Series is finished!");

//Write a program that will take in numbers from the user and sum them up.
// If the value entered by the user is 0 the program loop ends
// and the average of all the values entered is shown.

        System.out.print("Enter a  value to get the average (Enter 0 to end): ");
        int input1 = scan.nextInt();
        double sum= input1;                        // we need to declare values at the start
        int count=0;

        while(input1!=0){
          //  Scanner miniInput = new Scanner(System.in);//a new scanner
            System.out.print("Enter another value (Enter 0 to end): ");
            input1=scan.nextInt();
            sum = sum +input1;
            count++;
        }
            double avgInput=sum/(count);// we need to -1 count because it also counts 0 as one of the values if we set count=1;
            System.out.println("The average is: "+ avgInput);
            System.out.println("Done");


        int start=10;

        for (int i=start;i>0;i--){
            System.out.println(i);
        }
        System.out.println("Happy new Year");

*/

        for (int i = 1; i <= 2; i++) {
           //System.out.println(i);
            for (int j = 1; j <= 3; j++) {
                System.out.println(i);
                // System.out.println(j);
              // System.out.print(i + "," + j + " ");
            }
        }
//Regarding nested loops, the "inner loop" will be executed one time (the whole loop)for each iteration of the "outer loop".


}}