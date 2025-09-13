
/*Extend or Create a UnitConvertor utility class similar to the one shown in the notes
 to do the following.  Please define static methods for all the UnitConvertor class methods. 
 E.g. 
public static double convertFarhenheitToCelsius(double farhenheit) => 
Method to convert Fahrenheit to Celsius and return the value. Use the following code  
double farhenheit2celsius = (farhenheit - 32) * 5 / 9;
Method to convert Celsius to Fahrenheit and return the value. Use the following code  
double celsius2farhenheit = (celsius * 9 / 5) + 32;
Method to convert pounds to kilograms and return the value. Use the following code  
double pounds2kilograms = 0.453592;
Method to convert kilograms to pounds and return the value. Use the following code  
double kilograms2pounds = 2.20462; 
Method to convert gallons to liters and return the value. Use following code to convert   
double gallons2liters = 3.78541; 
Method to convert liters to gallons and return the value. Use following code to convert 
 double liters2gallons = 0.264172; 
 */
import java.util.*;
public class PhysicalUnitConverter {
    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
    public static double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static double convertPoundsToKilograms(double pounds) {
        return pounds * 0.453592;
    }

    public static double convertKilogramsToPounds(double kilograms) {
        return kilograms * 2.20462;
    }

    public static double convertGallonsToLiters(double gallons) {
        return gallons * 3.78541;
    }

    public static double convertLitersToGallons(double liters) {
        return liters * 0.264172;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Fahrenheit to convert to Celsius: ");
        double fahrenheit = sc.nextDouble();
        System.out.println(convertFahrenheitToCelsius(fahrenheit));

        System.out.print("Enter Celsius to convert to Fahrenheit: ");
        double celsius = sc.nextDouble();
        System.out.println(convertCelsiusToFahrenheit(celsius));

        System.out.print("Enter pounds to convert to kilograms: ");
        double pounds = sc.nextDouble();
        System.out.println(convertPoundsToKilograms(pounds) );

        System.out.print("Enter kilograms to convert to pounds: ");
        double kilograms = sc.nextDouble();
        System.out.println(convertKilogramsToPounds(kilograms));

        System.out.print("Enter gallons to convert to liters: ");
        double gallons = sc.nextDouble();
        System.out.println(convertGallonsToLiters(gallons) );

        System.out.print("Enter liters to convert to gallons: ");
        double liters = sc.nextDouble();
        System.out.println(convertLitersToGallons(liters));
    }
}

