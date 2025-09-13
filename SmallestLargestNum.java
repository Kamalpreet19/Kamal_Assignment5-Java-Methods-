/*Write a program to find the smallest and the largest of the 3 numbers.
Hint => 
Take user input for 3 numbers
Write a single method to find the smallest and largest of the three numbers
public static int[] findSmallestAndLargest(int number1, int number2, int number3)
 */

import java.util.*;
public class SmallestLargestNum {
    public static int[] findSmallestAndLargest(int number1, int number2, int number3){
        int largest=number1;
        int smallest=number1;
        if(number2 > largest ) {
            largest=number2;
        }
       else  if(number2<smallest) {
        smallest=number2;
       }
        if(number3 > largest ) {
            largest=number3;
        }
        else if(number3<smallest){
            smallest=number3;
        } 
        return new int[]{largest, smallest};

    }
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number:");
        int number1=sc.nextInt();

        System.out.println("Enter second number:");
        int number2=sc.nextInt();

        System.out.println("Enter third number:");
        int number3=sc.nextInt();

        int[] result=findSmallestAndLargest(number1, number2, number3);
        System.out.println("Largest:" + result[0]);
        System.out.println("Smallest:" + result[1]);

    }
    
}
