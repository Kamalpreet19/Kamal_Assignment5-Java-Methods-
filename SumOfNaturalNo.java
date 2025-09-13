/*Write a program to find the sum of n natural numbers using loop
Hint => Get integer input from the user. Write a Method to find the sum of n natural 
numbers using loop */


import java.util.*;
public class SumOfNaturalNo {
    
    int sumOfNum(int num){
        int sum=0;
        for(int i=0; i<=num; i++){
            sum=sum+i;
         }
          return sum;
        
    }

    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter the number:");
    int num=sc.nextInt();

    SumOfNaturalNo obj=new SumOfNaturalNo();
    int result=obj.sumOfNum(num);

    System.out.println("sum of n natural numbers:" + result);

    

    }
}

