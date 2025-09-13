/*Create a program to divide N number of chocolates among M children. Print the number 
of chocolates each child will get and also the remaining chocolates
Hint => 
Get an integer value from user for the numberOfchocolates and numberOfChildren.
Write the method to find the number of chocolates each child gets and number of remaining 
chocolates
public static int[] findRemainderAndQuotient(int number, int divisor)  */

import java.util.*;
public class ChocolatesDistribution {
    public static int[] chocolatesPerChild (int numberOfchocolates, int numberOfChildren){
        if (numberOfChildren!=0){
            int remainingChocolates=numberOfchocolates%numberOfChildren;
            int perChildChocolates=numberOfchocolates/numberOfChildren;
            return new int[]{remainingChocolates, perChildChocolates};

        }
        else{
            System.out.println("cannot divide by zero");
            return new int[]{0,0};
        }

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter number of chocolates:");
        int numberOfchocolates=sc.nextInt();

        System.out.print("enter number of children:");
        int numberOfChildren=sc.nextInt();

        int[] result=chocolatesPerChild (numberOfchocolates, numberOfChildren );
        System.out.println("remaining chocolates:" + result[0]);
        System.out.println("per child get chocolates:" + result[1]);

    }
    
}
