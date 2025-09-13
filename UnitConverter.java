/*Extend or Create a UnitConvertor utility class similar to the one shown in the notes
 to do the following. 
 Please define static methods for all the UnitConvertor class methods. E.g. 
public static double convertKmToMiles(double km) => 
Method To convert kilometers to miles and return the value. Use the following code  
double km2miles = 0.621371;
Method to convert miles to kilometers and return the value. Use the following code  
double miles2km = 1.60934;
Method to convert meters to feet and return the value. Use the following code to 
convert  double meters2feet = 3.28084;
Method to convert feet to meters and return the value. Use the following code to 
convert  double feet2meters = 0.3048; */

import java.util.*;
public class UnitConverter {
    public static double convertKmToMiles(double km) { 
        return km * 0.621371;
     } 
     public static double convertMilesToKm(double miles) { 
        return miles * 1.60934;
     }
      public static double convertMetersToFeet(double meters) { 
        return meters * 3.28084; 
    }
     public static double convertFeetToMeters(double feet) { 
        return feet * 0.3048; 
    } 
    public static void main(String args[]){
     Scanner sc = new Scanner(System.in);

        System.out.print("Enter kilometers to convert to miles: ");
        double km = sc.nextDouble();
        System.out.println(km + " km = " + convertKmToMiles(km) + " miles");

        System.out.print("Enter miles to convert to kilometers: ");
        double miles = sc.nextDouble();
        System.out.println(miles + " miles = " + convertMilesToKm(miles) + " km");

        System.out.print("Enter meters to convert to feet: ");
        double meters = sc.nextDouble();
        System.out.println(meters + " meters = " + convertMetersToFeet(meters) + " feet");

        System.out.print("Enter feet to convert to meters: ");
        double feet = sc.nextDouble();
        System.out.println(feet + " feet = " + convertFeetToMeters(feet) + " meters");
    } 
}

