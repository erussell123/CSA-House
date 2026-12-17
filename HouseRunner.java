/*  Name: Everett Russell
    Assignment: House Project Midterm
    Date: 12/16/2026
 */
import java.util.Scanner;
public class HouseRunner
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        //create 3 house objects (one with default values)
        House H1 = new House();
        House H2 = new House("123 road rd", true, 3, 2000);
        House H3 = new House("800 Worlds Fair Park Dr", false, 30, 50000);
        //compare two houses to each other and print the result
        System.out.println("House 1 and House 2 are the same: " + H1.equals(H2));

        //print one of the houses' instance variables
System.out.println(H2.getAddress());
        //change an instance variable for one of the houses
System.out.print("Please enter a new square footage for house 1: ");
int newSqft = input.nextInt();
while (newSqft < 0)
{
    System.out.print("Please enter a positive value: ");
    newSqft = input.nextInt();
}
H1.setSquareFeet(newSqft);
        //print one of the houses' descriptions
System.out.println(H2.toString());
    System.out.print("What time would you like the house showings to start? ");
    int startHour = input.nextInt();
    System.out.print("What time would you like the house showings to end?? ");
    int endHour = input.nextInt();
    System.out.print("How long will each showing last? ");
    int showingMinutes = input.nextInt();
    System.out.print("Number of possible showings: ");
    H2.printShowingSchedule(startHour, endHour, showingMinutes);
    }
    
}

/* Question 1: Methods and Control Structures—
* You’ll be asked to write program code to create objects
* of a class and call methods, and satisfy method specifications
* using expressions, conditional statements, and iterative statements.
*/

/* Question 2: Class Design— 
* You’ll be asked to write program code to define
* a new type by creating a class and satisfy method
* specifications using expressions, conditional statements,
* and iterative statements. 
*/
