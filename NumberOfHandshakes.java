/*Create a program to find the maximum number of handshakes among N number of students.*/

import java.util.*;
public class NumberOfHandshakes {
    Scanner sc=new Scanner(System.in);

    void handshakes(){
        System.out.print("Enter number of students:");
        int num=sc.nextInt();
        int maxHandshakes=(num*(num-1))/2;
        System.out.println("Maximum number of handshakes: " + maxHandshakes);
        }
        public static void main(String args[]){
            NumberOfHandshakes obj=new NumberOfHandshakes();
            obj.handshakes();
        }

    
}
