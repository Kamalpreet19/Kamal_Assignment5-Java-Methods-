/*Write a program to input the Principal, Rate, and Time values and 
calculate Simple Interest.*/

import java.util.*;
public class SimpleInterest{
      Scanner sc=new Scanner(System.in);

        void CalculateInterest(){
        System.out.print("Enter Principal:");
        double principal=sc.nextDouble();

        System.out.print("Enter Rate:");
        double rate=sc.nextDouble();

        System.out.print("Enter Time:");
        double time=sc.nextDouble();

        double SI=(principal*rate*time)/100;
        System.out.println("Simple Interest is " + SI + " for principal " + principal + " for rate " + rate + " for time " + time);
      }

      public static void main(String args[]){
        SimpleInterest obj=new SimpleInterest();
        obj.CalculateInterest();
      }
}
