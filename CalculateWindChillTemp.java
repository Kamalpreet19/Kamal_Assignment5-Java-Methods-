/*Write a program calculate the wind chill temperature given the temperature and 
wind speed
Hint => 
Write a method to calculate the wind chill temperature using the formula 
windChill = 35.74 + 0.6215 *temp + (0.4275*temp - 35.75) * windSpeed0.16 
public double calculateWindChill(double temperature, double windSpeed)
 */

import java.util.*;
public class CalculateWindChillTemp {
     public double calculateWindChill(double temp, double windSpeed) {
        double calculateTemperature = 35.74 + 0.6215 * temp  + (0.4275 * temp - 35.75) * Math.pow(windSpeed, 0.16);
        return calculateTemperature;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the temperature : ");
        double temp = sc.nextDouble();

        System.out.print("Enter the wind speed : ");
        double windSpeed = sc.nextDouble();

        CalculateWindChillTemp obj = new CalculateWindChillTemp();
        double result = obj.calculateWindChill(temp, windSpeed);

        System.out.println("The Wind Chill Temperature is: " + result);
    }
}
