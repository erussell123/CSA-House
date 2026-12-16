public class House
{
    //create 4 instance variables (one String, one boolean, two integers)
    private String address;
    private boolean forSale;
    private int numberOfBedrooms;
    private int squareFeet;
    //create a default constructor
    public House(){
    address = null;
    forsale = false;
    numberOfBedrooms = 0;
    squareFeet = 0;
    }
    //create a constructor
    public House (String a, boolean f, int n, int s){
    address = a;
    forSale = f;
    numberOfBedrooms = n;
    squareFeet = s;
    }
    //create 4 accessors/"Getters"
    public String getAddress(){
return address;
    }
    public boolean getForSale(){
return forSale;
    }
    public int getNumberOfBedrooms(){
return numberOfBedrooms;
    }
    public int getSquareFeet(){
return squareFeet;
    }
    //create 4 mutators/"Setters"
public void setAddress(String newAddress){
address = newAddress;
}
public void setForSale(boolean newForSale){
forSale = newForSale;
}
public void setNumberOfBedrooms(int newNumberOfBedrooms){
numberOfBedrooms = newNumberOfBedrooms;
}
public void setSquareFeet(int newSquareFeet){
squareFeet = newSquareFeet;
}
    //create a toString method
public String toString(){
return "Address: " + address + ", for sale: " + forSale + ", number of bedrooms: " + numberOfBedrooms + ", square feet: " + squareFeet; 
}
    //create a .equals method
    public boolean equals(

    
    public int printShowingSchedule(int startHour, int endHour, int showingMinutes){
    /*create a method that prints the showing schedule
    * by asking the user for a showing start time, showing
    * end time, and how long each showing will last. Return the
    * number of possible showings during that time frame.
    */
import java.util.Scanner;
Scanner input = new Scanner(System.in);
System.out.println("When will the showing start?");
startHour = input.nextInt();
System.out.println("When will the showing end?");
endHour = input.nextInt();
showingMinutes = (endHour - startHour) * 60;
return "The tour will start at " + startHour + ":00 and will end at " + endHour + ":00. It will last for " + showingMinutes + " Minutes.";
    }
}
