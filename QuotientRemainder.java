/*Write a program to take 2 numbers and print their quotient and remainder
Hint => 
Take user input as integer
Use division operator (/) for quotient and moduli operator (%) for remainder
Write Method to find the reminder and the quotient of a number 
public static int[] findRemainderAndQuotient(int number, int divisor)  */

import java.util.*;
public class QuotientRemainder {
    public static int[] findRemainderAndQuotient(int number, int divisor){
        
        if(divisor!=0){
           int remainder=number%divisor;
           int quotient=number/divisor;
           return new int[] {remainder,quotient};
        }
        else{
            System.out.println("Invalid number ");
            return new int[] {0,0};
        }
        
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter  number:");
        int number=sc.nextInt();

        System.out.print("Enter divisor:");
        int divisor=sc.nextInt();

        int[] result=findRemainderAndQuotient(number, divisor);
        System.out.println("remainder:" + result[0]);
        System.out.println("quotient:" + result[1]);

    }
}

