import java.util.Scanner;
public class House
{
    
    Scanner input = new Scanner(System.in);
    //create 4 instance variables (one String, one boolean, two integers)
    private String address;
    private boolean forSale;
    private int numberOfBedrooms;
    private int squareFeet;
    //create a default constructor
    public House(){
    address = null;
    forSale = false;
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
    public boolean equals(House h1, House h2){
    if(h1.getAddress() == h2.getAddress() && h1.getForSale() == h2.getForSale() && h1.getNumberOfBedrooms() == h2.getNumberOfBedrooms() && h1.getSquareFeet() == h2.getSquareFeet())
    {
        return true;
    }
    else{
        return false;
    }
    }
    
    public int printShowingSchedule(int startHour, int endHour, int showingMinutes){
    /*create a method that prints the showing schedule
    * by asking the user for a showing start time, showing
    * end time, and how long each showing will last. Return the
    * number of possible showings during that time frame.
    */
int possibleShowings = (endHour - startHour) * 60 / showingMinutes;
System.out.println(possibleShowings);

return 1;

   }
}
