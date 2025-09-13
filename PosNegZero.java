/*Write a program to check whether a number is positive, negative or zero */

import java.util.*;
public class PosNegZero {
    

    int check(int num){
        
        if (num>0){
            return 1;
        }
        else if(num<0){
            return -1;
        }
        else{
            return 0;
        }
    }
      public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a number:");
        int num=sc.nextInt();
        
        PosNegZero obj=new PosNegZero();
        int result=obj.check(num);

        if(result==1){
            System.out.println("Number is positive");
        }
        else if(result==-1){
            System.out.println("Number is negtive");
        }
        else{
            System.out.println("Number is zero");
        }
      }  
}
