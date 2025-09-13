/*Displaying the Calendar requires 2 for loops. 
The first for loop up to the first day to get the proper indentation. As in the example 
above 3 spaces from Sun to Thu as to be set as July 1st starts on Fri
The Second for loop Displays the days of the month starting from 1 to the number of days. 
Add proper indentation for single-digit days using %3d to display the integer right-justified 
in a field of width 3. Please note to move to the next line after Sat
 */

import java.util.Random;
import java.util.Scanner;

public class CalenderDisplay {
    public static String getMonthName(int month) {
        String[] months = {"January","February","March","April","May","June","July","August","September","October","November","December"};
        return months[month - 1];
    }

    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static int getDaysInMonth(int month, int year) {
        int[] days = {31,28,31,30,31,30,31,31,30,31,30,31};
        if(month == 2 && isLeapYear(year)) return 29;
        return days[month - 1];
    }

    public static int getFirstDay(int month, int year) {
        int q = 1; 
        int m = month;
        int y = year;
        if(m < 3) { 
            m += 12;
            y -= 1;
        }
        int K = y % 100;
        int J = y / 100;
        int h = (q + 13*(m + 1)/5 + K + K/4 + J/4 + 5*J) % 7;
       
        int day = ((h + 6) % 7); 
        return day;
    }

    public static void displayCalendar(int month, int year) {
        System.out.println("     " + getMonthName(month) + " " + year);
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");

        int firstDay = getFirstDay(month, year);
        int daysInMonth = getDaysInMonth(month, year);

        for(int i=0; i<firstDay; i++) {
            System.out.print("    ");
        }

        for(int day=1; day<=daysInMonth; day++) {
            System.out.printf("%3d ", day);
            if((day + firstDay) % 7 == 0) System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();
        System.out.print("Enter year: ");
        int year = sc.nextInt();

        displayCalendar(month, year);
        
    }
}
    