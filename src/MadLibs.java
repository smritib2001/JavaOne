import java.util.Scanner;

public class MadLibs {
public static void main(String[] args){

    Scanner scanner=new Scanner(System.in);

    String adjective1; //describe something
    String noun1; // person,place or thing
    String verb;// it's an action ,sleeping or running
    String adjective2; //describe something
    String adjective3; //describe something

    System.out.print("Enter an adjective(Description): ");
    adjective1=scanner.nextLine();
    System.out.print("Enter a noun(animal or person): ");
    noun1=scanner.nextLine();
    System.out.print("Enter a verb ends with -ing(action): ");
    verb=scanner.nextLine();
    System.out.print("Enter an adjective(Description): ");
    adjective2=scanner.nextLine();
    System.out.println("Enter an adjective(Description): ");
    adjective3=scanner.nextLine();



    System.out.println("Today I went to a "+ adjective1 +" zoo");
    System.out.println("In an exhibit, I saw a "+ noun1 +".");
    System.out.println(noun1+" was "+ adjective2 +" and "+ verb+ "!");
    System.out.println("I was "+ adjective3 +"!");







}


}
