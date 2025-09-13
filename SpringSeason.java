/*Write a program SpringSeason that takes two int values month and day from the command 
line and prints “Its a Spring Season” otherwise prints “Not a Spring Season”. 
Hint => Spring Season is from March 20 to June 20. Write a Method to check for 
Spring season and return a boolean true or false  */


public class SpringSeason {
    

    boolean checkSpring(int month, int day){
    if((month==3 && day>=20 )||
       (month==4 && day>=1 && day<=30)||
       (month==5 && day>=1 && day<=31)||
        (month==6 && day<=20))
        return true;
    else
    {
        return false;
    }
    }
    public static void main(String args[]){
        int month=Integer.parseInt(args[0]);
        int day=Integer.parseInt(args[1]);
        
        SpringSeason obj=new SpringSeason();
        boolean result=obj.checkSpring(month, day);

        if(result){
            System.out.println("It is Spring Season");
        }
        else{
            System.out.println("It is not a Spring Season");
        }
    }
}
