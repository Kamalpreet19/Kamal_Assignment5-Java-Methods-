/* An athlete runs in a triangular park with sides provided as input by the user in meters.
 If the athlete wants to complete a 5 km run, then how many rounds must the athlete
  complete*/


 import java.util.*;
 public class AthleteRunRounds{
    Scanner sc=new Scanner(System.in);

    void ParkRound(){
        System.out.print("Enter side1 of park in meters :");
        double side1=sc.nextDouble();

        System.out.print("Enter side2 of park in meters :");
        double side2=sc.nextDouble();

        System.out.print("Enter side3 of park in meters :");
        double side3=sc.nextDouble();

        double perimeter=side1 + side2 + side3;
        double totalDistance=5000;
        double round=totalDistance/perimeter;
        System.out.println("Number of rounds user needs to complete 5km run are:" +round);
        
    }
    public static void main(String args[]){
        AthleteRunRounds obj=new AthleteRunRounds();
        obj.ParkRound();
    }
 }